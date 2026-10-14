package com.acme.finance.leasing.remeasurement.plan;

/** One step of the lenient remeasurement ledger calculation. */
public interface LenientRemeasurementLedgerFactor {
    String describe();

    double adjust(LenientRemeasurementLedger item, double value);
}
