package com.acme.finance.leasing.renewal.summary;

/** One step of the renewal allocation calculation. */
public interface RenewalAllocationStep {
    String describe();

    double adjust(RenewalAllocation item, double value);
}
