package com.acme.finance.taxops.taxlot.bundle;

/** One step of the tax lot allocation calculation. */
public interface TaxLotAllocationStep {
    String describe();

    double adjust(TaxLotAllocation item, double value);
}
