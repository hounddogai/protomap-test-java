package com.acme.finance.investor.allocation.entry;

/** One step of the allocation baseline calculation. */
public interface AllocationBaselineModifier {
    String describe();

    double adjust(AllocationBaseline item, double value);
}
