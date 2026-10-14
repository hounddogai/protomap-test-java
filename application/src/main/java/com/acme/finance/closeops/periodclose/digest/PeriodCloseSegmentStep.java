package com.acme.finance.closeops.periodclose.digest;

/** One step of the period close segment calculation. */
public interface PeriodCloseSegmentStep {
    String describe();

    double adjust(PeriodCloseSegment item, double value);
}
