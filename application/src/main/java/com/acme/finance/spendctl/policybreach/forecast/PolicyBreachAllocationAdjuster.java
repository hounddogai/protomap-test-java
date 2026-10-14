package com.acme.finance.spendctl.policybreach.forecast;

/** One step of the policy breach allocation calculation. */
public interface PolicyBreachAllocationAdjuster {
    String describe();

    double adjust(PolicyBreachAllocation item, double value);
}
