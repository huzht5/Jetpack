package com.hzt.jetpack.hilt

import android.content.Context
import android.util.Log
import dagger.hilt.android.qualifiers.ActivityContext
import dagger.hilt.android.scopes.ActivityScoped
import javax.inject.Inject

@ActivityScoped
class AnalyticsAdapter @Inject constructor(
    @ActivityContext private val context: Context,
    @AnalyticsModule.RetrofitImpl val service: AnalyticsService,
) {
    fun test() {
        Log.d("AnalyticsAdapter", "hzt0123[test]")
        service.analyticsMethods()
    }
}