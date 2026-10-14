package com.acme.finance.taxops.filing.allocation;

/** One step of the capped filing allocation calculation. */
public interface CappedFilingAllocationModifier {
    String describe();

    double adjust(CappedFilingAllocation item, double value);
}
