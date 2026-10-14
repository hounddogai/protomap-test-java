package com.acme.finance.cashmgmt.sweep.bundle;

public final class TieredSweepForecasts {
    private TieredSweepForecasts() {}

    /** Starts a tiered sweep forecast in status draft. */
    public static TieredSweepForecast newTieredSweepForecast(String code, String title) {
        return new TieredSweepForecast(code, title, 0.0, 0.0, 0.0, 0, 0, TieredSweepForecastStatus.DRAFT);
    }
}
