package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

/** One step of the seasonal performance obligation segment calculation. */
public interface SeasonalPerformanceObligationSegmentStep {
    String describe();

    double adjust(SeasonalPerformanceObligationSegment item, double value);
}
