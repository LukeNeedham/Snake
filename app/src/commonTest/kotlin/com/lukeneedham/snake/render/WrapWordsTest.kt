package com.lukeneedham.snake.render

import kotlin.test.Test
import kotlin.test.assertEquals

class WrapWordsTest {

    @Test
    fun aShortTextStaysOnOneLine() {
        assertEquals(listOf("Snake goes faster."), wrapWords("Snake goes faster.", 21))
    }

    @Test
    fun aLongTextBreaksBetweenWords() {
        assertEquals(
            listOf("Sprinting is faster", "and costs less food."),
            wrapWords("Sprinting is faster and costs less food.", 21),
        )
    }
}
