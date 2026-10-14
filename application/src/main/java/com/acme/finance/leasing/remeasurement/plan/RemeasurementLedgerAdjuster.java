package com.acme.finance.leasing.remeasurement.plan;

/** One step of the remeasurement ledger calculation. */
public interface RemeasurementLedgerAdjuster {
    String describe();

    double adjust(RemeasurementLedger item, double value);
}
