package com.acme.finance.fpna.allocation.rollup;

/** One step of the scheduled allocation exception calculation. */
public interface ScheduledAllocationExceptionModifier {
    String describe();

    double adjust(ScheduledAllocationException item, double value);
}
