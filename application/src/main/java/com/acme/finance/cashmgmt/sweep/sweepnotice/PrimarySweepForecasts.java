package com.acme.finance.cashmgmt.sweep.sweepnotice;

public final class PrimarySweepForecasts {
    private PrimarySweepForecasts() {}

    /** Starts a primary sweep forecast in status created. */
    public static PrimarySweepForecast newPrimarySweepForecast(String code, String name) {
        return new PrimarySweepForecast(code, name, 0, 0, "", 0, "", 0, 0, "", 0, PrimarySweepForecastStatus.CREATED);
    }
}
