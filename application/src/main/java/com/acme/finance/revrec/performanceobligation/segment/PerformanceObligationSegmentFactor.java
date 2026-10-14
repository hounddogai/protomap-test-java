package com.acme.finance.revrec.performanceobligation.segment;

/** One step of the performance obligation segment calculation. */
public interface PerformanceObligationSegmentFactor {
    String describe();

    double adjust(PerformanceObligationSegment item, double value);
}
