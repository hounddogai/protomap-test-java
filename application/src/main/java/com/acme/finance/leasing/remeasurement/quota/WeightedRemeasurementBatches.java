package com.acme.finance.leasing.remeasurement.quota;

public final class WeightedRemeasurementBatches {
    private WeightedRemeasurementBatches() {}

    /** Starts a weighted remeasurement batch in status new. */
    public static WeightedRemeasurementBatch newWeightedRemeasurementBatch(String code, String title) {
        return new WeightedRemeasurementBatch(
                code,
                title,
                0,
                "",
                false,
                false,
                0,
                0,
                WeightedRemeasurementBatchStatus.NEW);
    }
}
