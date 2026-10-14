package com.acme.finance.cashmgmt.sweep.batch;

public final class WeightedSweepForecasts {
    private WeightedSweepForecasts() {}

    /** Starts a weighted sweep forecast in status created. */
    public static WeightedSweepForecast newWeightedSweepForecast(String code, String label) {
        return new WeightedSweepForecast(code, label, 0, false, 0, "", 0, 0.0, WeightedSweepForecastStatus.CREATED);
    }
}
