package com.acme.finance.revrec.schedule.segment;

public final class ScheduleForecasts {
    private ScheduleForecasts() {}

    /** Starts a schedule forecast in status idle. */
    public static ScheduleForecast newScheduleForecast(String code, String label) {
        return new ScheduleForecast(code, label, 0, "", "", 0.0, 0.0, false, ScheduleForecastStatus.IDLE);
    }
}
