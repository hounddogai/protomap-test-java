package com.acme.finance.taxops.taxlot.plan;

/** One step of the tax lot snapshot calculation. */
public interface TaxLotSnapshotAdjuster {
    String describe();

    double adjust(TaxLotSnapshot item, double value);
}
