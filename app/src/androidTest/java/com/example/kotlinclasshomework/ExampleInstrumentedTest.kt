package com.example.kotlinclasshomework

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.kotlinclasshomework.kotlinClass.JavaProgrammer
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun useAppContext() {
        val javaProgrammer = JavaProgrammer()
        javaProgrammer.work()
        javaProgrammer.haveLunch()
        javaProgrammer.goHome()
    }
}
