package com.hzt.jetpack.hilt

import android.util.Log
import javax.inject.Inject

class AnalyticsServiceImpl @Inject constructor(

) : AnalyticsService {

    override fun analyticsMethods() {
        Log.d("AnalyticsServiceImpl", "hzt0123[analyticsMethods]")
    }
}