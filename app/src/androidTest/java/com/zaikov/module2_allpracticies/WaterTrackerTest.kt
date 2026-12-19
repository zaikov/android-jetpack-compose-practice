package com.zaikov.module2_allpracticies

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest{

    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setup(){
        composeTestRule.setContent {
            WaterTracker()
        }
    }

    //тест 1: проверка добавления воды
    @Test
    fun addWaterTest(){
        composeTestRule.onNodeWithText("+250 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("+250 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("+250 мл").assertIsDisplayed()
    }

    //тест 2: проверка завершения дня
    @Test
    fun finishDayTest(){
        composeTestRule.onNodeWithText("Завершить день").assertIsDisplayed()

        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("+250 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("Завершить день").performClick()

        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    //тест 3: проверка увеличения количества успешных дней
    @Test
    fun daysCountTest(){
        composeTestRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()

        repeat(6){
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }

        composeTestRule.onNodeWithText("1500 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд: 1").assertIsDisplayed()

        repeat(7){
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }

        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд: 2").assertIsDisplayed()
    }
}