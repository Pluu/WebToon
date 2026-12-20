package com.pluu.webtoon.weekly.ui.day

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pluu.webtoon.ui.compose.WebToonTheme

@Composable
fun WeeklyStatusBadge(
    text: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color,
) {
    Text(
        text = text,
        color = Color.White,
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 6.dp, vertical = 2.dp)
    )
}

@Preview
@Composable
private fun WeeklyStatusBadgePreview() {
    WebToonTheme {
        WeeklyStatusBadge(
            text = "UP",
            backgroundColor = Color.Red
        )
    }
}