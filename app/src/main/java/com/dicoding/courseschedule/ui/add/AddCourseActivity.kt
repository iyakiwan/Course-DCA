package com.dicoding.courseschedule.ui.add

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.dicoding.courseschedule.R
import com.dicoding.courseschedule.util.PATTERN_DECIMAL
import com.dicoding.courseschedule.util.TimePickerFragment
import java.text.DecimalFormat

class AddCourseActivity : AppCompatActivity(), TimePickerFragment.DialogTimeListener {

    private lateinit var viewModel: AddCourseViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_course)

        val timePickerFragment = TimePickerFragment()
        val ibStartTime = findViewById<ImageButton>(R.id.ib_start_time)
        val ibEndTime = findViewById<ImageButton>(R.id.ib_end_time)

        ibStartTime.setOnClickListener {
            timePickerFragment.show(supportFragmentManager, START)
        }

        ibEndTime.setOnClickListener {
            timePickerFragment.show(supportFragmentManager, END)
        }

        val factory = AddCourseViewModelFactory.createFactory(this)
        viewModel = ViewModelProvider(this, factory)[AddCourseViewModel::class.java]
        viewModel.saved
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_add, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_insert -> {
                val courseName = findViewById<TextView>(R.id.et_course_name)
                val courseDay = findViewById<Spinner>(R.id.sp_course_day)
                val lecturer = findViewById<TextView>(R.id.et_lecturer)
                val note = findViewById<TextView>(R.id.et_note)
                val startTime = findViewById<TextView>(R.id.tv_start_time_value)
                val endTime = findViewById<TextView>(R.id.tv_end_time_value)

                viewModel.insertCourse(
                    courseName.text.toString(), courseDay.selectedItemPosition,
                    startTime.text.toString(), endTime.text.toString(),
                    lecturer.text.toString(), note.text.toString()
                )

                onBackPressedDispatcher.onBackPressed()
                true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onDialogTimeSet(tag: String?, hour: Int, minute: Int) {
        val formatTime = DecimalFormat(PATTERN_DECIMAL)
        val time = "${formatTime.format(hour)}:${formatTime.format(minute)}"
        val startTime = findViewById<TextView>(R.id.tv_start_time_value)
        val endTime = findViewById<TextView>(R.id.tv_end_time_value)

        if (tag == START) {
            startTime.text = time
        } else {
            endTime.text = time
        }
    }

    companion object {
        const val START = "start"
        const val END = "end"
    }
}