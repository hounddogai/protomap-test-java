package com.acme.finance.investor.allocation.window;

/** One step of the allocation target calculation. */
public interface AllocationTargetAdjuster {
    String describe();

    double adjust(AllocationTarget item, double value);
}
