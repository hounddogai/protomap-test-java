package com.acme.finance.cashmgmt.forecast.estimate;

public final class WeightedForecastCycles {
    private WeightedForecastCycles() {}

    /** Starts a weighted forecast cycle in status draft. */
    public static WeightedForecastCycle newWeightedForecastCycle(String code, String label) {
        return new WeightedForecastCycle(
                code,
                label,
                "",
                0.0,
                "",
                false,
                false,
                false,
                "",
                0,
                WeightedForecastCycleStatus.DRAFT);
    }
}
