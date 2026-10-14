package com.acme.finance.investor.allocation.allocationassignment;

/** One step of the global allocation entry calculation. */
public interface GlobalAllocationEntryFactor {
    String describe();

    double adjust(GlobalAllocationEntry item, double value);
}
