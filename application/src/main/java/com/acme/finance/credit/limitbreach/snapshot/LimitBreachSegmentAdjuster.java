package com.acme.finance.credit.limitbreach.snapshot;

/** One step of the limit breach segment calculation. */
public interface LimitBreachSegmentAdjuster {
    String describe();

    double adjust(LimitBreachSegment item, double value);
}
