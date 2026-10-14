package com.acme.finance.fpna.allocation.estimate;

/** One step of the allocation schedule calculation. */
public interface AllocationScheduleFactor {
    String describe();

    double adjust(AllocationSchedule item, double value);
}
