package com.acme.finance.taxops.filing.manifest;

/** One step of the filing allocation calculation. */
public interface FilingAllocationAdjuster {
    String describe();

    double adjust(FilingAllocation item, double value);
}
