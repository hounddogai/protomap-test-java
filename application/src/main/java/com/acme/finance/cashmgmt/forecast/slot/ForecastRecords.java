package com.acme.finance.cashmgmt.forecast.slot;

public final class ForecastRecords {
    private ForecastRecords() {}

    /** Starts a forecast record in status idle. */
    public static ForecastRecord newForecastRecord(String code, String title) {
        return new ForecastRecord(code, title, 0.0, "", 0, ForecastRecordStatus.IDLE);
    }
}
