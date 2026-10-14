package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

/** One step of the tiered performance obligation segment calculation. */
public interface TieredPerformanceObligationSegmentFactor {
    String describe();

    double adjust(TieredPerformanceObligationSegment item, double value);
}
