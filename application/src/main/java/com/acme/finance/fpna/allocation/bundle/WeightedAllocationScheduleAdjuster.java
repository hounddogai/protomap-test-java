package com.acme.finance.fpna.allocation.bundle;

/** One step of the weighted allocation schedule calculation. */
public interface WeightedAllocationScheduleAdjuster {
    String describe();

    double adjust(WeightedAllocationSchedule item, double value);
}
