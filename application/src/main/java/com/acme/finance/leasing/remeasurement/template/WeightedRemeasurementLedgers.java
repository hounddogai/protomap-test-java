package com.acme.finance.leasing.remeasurement.template;

public final class WeightedRemeasurementLedgers {
    private WeightedRemeasurementLedgers() {}

    /** Starts a weighted remeasurement ledger in status draft. */
    public static WeightedRemeasurementLedger newWeightedRemeasurementLedger(String code, String name) {
        return new WeightedRemeasurementLedger(code, name, 0.0, false, 0, 0, WeightedRemeasurementLedgerStatus.DRAFT);
    }
}
