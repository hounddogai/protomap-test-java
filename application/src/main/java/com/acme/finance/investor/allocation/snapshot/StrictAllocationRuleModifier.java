package com.acme.finance.investor.allocation.snapshot;

/** One step of the strict allocation rule calculation. */
public interface StrictAllocationRuleModifier {
    String describe();

    double adjust(StrictAllocationRule item, double value);
}
