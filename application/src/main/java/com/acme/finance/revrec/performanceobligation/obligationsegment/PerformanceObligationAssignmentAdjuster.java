package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** One step of the performance obligation assignment calculation. */
public interface PerformanceObligationAssignmentAdjuster {
    String describe();

    double adjust(PerformanceObligationAssignment item, double value);
}
