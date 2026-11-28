package com.aliothmoon.maafw.di

import com.aliothmoon.maafw.schedule.ScheduleAlarmManager
import com.aliothmoon.maafw.schedule.ScheduleMissedReporter
import com.aliothmoon.maafw.schedule.ScheduleStrategyStore
import com.aliothmoon.maafw.schedule.ScheduleTriggerLog
import com.aliothmoon.maafw.schedule.ShizukuDownMonitor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val scheduleModule = module {
    // 定时：两个 receiver 与 FGS 都从 GlobalContext 取，必须是 single
    single { ScheduleStrategyStore(androidContext()) }
    single { ScheduleAlarmManager(androidContext()) }
    single { ScheduleTriggerLog() }
    single { ScheduleMissedReporter(alarms = get(), store = get(), triggerLog = get(), notifications = get()) }
    single {
        ShizukuDownMonitor(
            context = androidContext(),
            access = get(),
            appSettings = get(),
            store = get(),
            notifications = get(),
        )
    }
}