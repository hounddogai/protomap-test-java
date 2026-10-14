package com.acme.finance.leasing.remeasurement.template;

/** One step of the manual remeasurement ledger calculation. */
public interface ManualRemeasurementLedgerFactor {
    String describe();

    double adjust(ManualRemeasurementLedger item, double value);
}
