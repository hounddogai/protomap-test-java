package com.acme.finance.credit.covenant.allocation;

/** One step of the covenant allocation calculation. */
public interface CovenantAllocationAdjuster {
    String describe();

    double adjust(CovenantAllocation item, double value);
}
