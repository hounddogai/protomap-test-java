package com.acme.finance.cashmgmt.sweep.forecast;

public final class SweepForecasts {
    private SweepForecasts() {}

    /** Starts a sweep forecast in status planned. */
    public static SweepForecast newSweepForecast(String code, String title) {
        return new SweepForecast(code, title, "", false, false, "", 0, 0.0, 0.0, SweepForecastStatus.PLANNED);
    }
}
