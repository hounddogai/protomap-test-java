package com.acme.finance.spendctl.spendlimit.allocation;

/** One step of the spend limit allocation calculation. */
public interface SpendLimitAllocationFactor {
    String describe();

    double adjust(SpendLimitAllocation item, double value);
}
