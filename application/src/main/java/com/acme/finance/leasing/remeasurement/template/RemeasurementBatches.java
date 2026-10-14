package com.acme.finance.leasing.remeasurement.template;

public final class RemeasurementBatches {
    private RemeasurementBatches() {}

    /** Starts a remeasurement batch in status new. */
    public static RemeasurementBatch newRemeasurementBatch(String code, String name) {
        return new RemeasurementBatch(code, name, 0.0, false, "", RemeasurementBatchStatus.NEW);
    }
}
