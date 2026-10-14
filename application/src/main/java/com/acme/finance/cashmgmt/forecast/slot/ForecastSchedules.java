package com.acme.finance.cashmgmt.forecast.slot;

public final class ForecastSchedules {
    private ForecastSchedules() {}

    /** Starts a forecast schedule in status open. */
    public static ForecastSchedule newForecastSchedule(String code, String name) {
        return new ForecastSchedule(code, name, 0, 0, "", "", 0.0, "", false, 0.0, ForecastScheduleStatus.OPEN);
    }
}
