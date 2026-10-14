package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** One step of the legacy performance obligation segment calculation. */
public interface LegacyPerformanceObligationSegmentAdjuster {
    String describe();

    double adjust(LegacyPerformanceObligationSegment item, double value);
}
