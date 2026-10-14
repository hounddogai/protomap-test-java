package com.acme.finance.investor.allocation.item;

/** One step of the allocation rule calculation. */
public interface AllocationRuleStep {
    String describe();

    double adjust(AllocationRule item, double value);
}
