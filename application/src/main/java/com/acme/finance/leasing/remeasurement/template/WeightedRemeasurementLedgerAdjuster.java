package com.acme.finance.leasing.remeasurement.template;

/** One step of the weighted remeasurement ledger calculation. */
public interface WeightedRemeasurementLedgerAdjuster {
    String describe();

    double adjust(WeightedRemeasurementLedger item, double value);
}
