package com.acme.finance.cashmgmt.forecast.forecastreservation;

public final class RollingForecastRecords {
    private RollingForecastRecords() {}

    /** Starts a rolling forecast record in status idle. */
    public static RollingForecastRecord newRollingForecastRecord(String code, String title) {
        return new RollingForecastRecord(code, title, 0, "", 0.0, 0, "", 0.0, 0, "", RollingForecastRecordStatus.IDLE);
    }
}
