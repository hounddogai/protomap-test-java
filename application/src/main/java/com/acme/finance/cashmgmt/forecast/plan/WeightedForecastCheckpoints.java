package com.acme.finance.cashmgmt.forecast.plan;

public final class WeightedForecastCheckpoints {
    private WeightedForecastCheckpoints() {}

    /** Starts a weighted forecast checkpoint in status new. */
    public static WeightedForecastCheckpoint newWeightedForecastCheckpoint(String code, String label) {
        return new WeightedForecastCheckpoint(
                code,
                label,
                "",
                0,
                "",
                0.0,
                0,
                0.0,
                "",
                0,
                WeightedForecastCheckpointStatus.NEW);
    }
}
