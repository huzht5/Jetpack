package com.hzt.jetpack

import android.content.Context
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layoutId
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.ConstraintSet
import com.hzt.jetpack.hilt.AnalyticsAdapter
import com.hzt.jetpack.hilt.AnalyticsModule
import com.hzt.jetpack.hilt.AnalyticsService
import com.hzt.jetpack.viewmodel.CounterViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val viewmodel: CounterViewModel by viewModels()

    @ApplicationContext
    @Inject
    lateinit var context: Context
    @Inject
    lateinit var analytics: AnalyticsAdapter
    @AnalyticsModule.OtherImpl
    @Inject
    lateinit var service: AnalyticsService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Greeting(
                viewmodel = viewmodel,
                modifier = Modifier.fillMaxSize(),
            )
        }
        analytics.test()
        service.analyticsMethods()
    }
}

@Composable
fun Greeting(
    viewmodel: CounterViewModel,
    modifier: Modifier,
) {
    val count by viewmodel.count.collectAsState()
    ConstraintLayout(
        modifier = modifier.background(Color.Red),
        constraintSet = getConstraintSet(),
    ) {
        Text(
            modifier = Modifier
                .layoutId("text")
                .background(Color.Green),
            text = "Hello $count!",
            color = Color(0xFF000000),
        )
        Button(
            modifier = Modifier.layoutId("button"),
            onClick = { viewmodel.increment() },
        ) {
            Text("点击")
        }
    }
}

private fun getConstraintSet(): ConstraintSet = ConstraintSet {
    val text = createRefFor("text")
    val button = createRefFor("button")

    constrain(text) {
        start.linkTo(parent.start)
        end.linkTo(parent.end)
        top.linkTo(parent.top)
    }
    constrain(button) {
        start.linkTo(parent.start)
        end.linkTo(parent.end)
        top.linkTo(text.bottom)
    }
}