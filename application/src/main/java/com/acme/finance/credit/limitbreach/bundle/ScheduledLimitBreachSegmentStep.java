package com.acme.finance.credit.limitbreach.bundle;

/** One step of the scheduled limit breach segment calculation. */
public interface ScheduledLimitBreachSegmentStep {
    String describe();

    double adjust(ScheduledLimitBreachSegment item, double value);
}
