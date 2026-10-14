package com.acme.finance.investor.nav.threshold;

/** One step of the nav segment calculation. */
public interface NavSegmentStep {
    String describe();

    double adjust(NavSegment item, double value);
}
