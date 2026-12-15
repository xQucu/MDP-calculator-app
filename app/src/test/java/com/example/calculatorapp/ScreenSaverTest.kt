package com.example.calculatorapp

import androidx.compose.runtime.saveable.SaverScope
import org.junit.Assert.assertEquals
import org.junit.Test

class ScreenSaverTest {
    private val allowAllScope = SaverScope { true }

    @Test
    fun saver_roundTripsMainMenu() {
        val saved = with(Screen.Saver) { allowAllScope.save(Screen.MainMenu) }
        val restored = Screen.Saver.restore(saved!!)
        assertEquals(Screen.MainMenu, restored)
    }

    @Test
    fun saver_roundTripsSimpleCalculator() {
        val original = Screen.Calculator(isAdvanced = false)
        val saved = with(Screen.Saver) { allowAllScope.save(original) }
        val restored = Screen.Saver.restore(saved!!)
        assertEquals(original, restored)
    }

    @Test
    fun saver_roundTripsAdvancedCalculator() {
        val original = Screen.Calculator(isAdvanced = true)
        val saved = with(Screen.Saver) { allowAllScope.save(original) }
        val restored = Screen.Saver.restore(saved!!)
        assertEquals(original, restored)
    }
}
