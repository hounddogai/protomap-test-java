package com.acme.finance.leasing.remeasurement.baseline;

public final class WeightedRemeasurementBaselines {
    private WeightedRemeasurementBaselines() {}

    /** Starts a weighted remeasurement baseline in status created. */
    public static WeightedRemeasurementBaseline newWeightedRemeasurementBaseline(String code, String label) {
        return new WeightedRemeasurementBaseline(
                code,
                label,
                0.0,
                false,
                0.0,
                0,
                "",
                "",
                "",
                "",
                WeightedRemeasurementBaselineStatus.CREATED);
    }
}
