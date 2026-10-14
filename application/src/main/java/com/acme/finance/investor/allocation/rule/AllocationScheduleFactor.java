package com.acme.finance.investor.allocation.rule;

/** One step of the allocation schedule calculation. */
public interface AllocationScheduleFactor {
    String describe();

    double adjust(AllocationSchedule item, double value);
}
