package com.acme.finance.revrec.performanceobligation.adjustment;

/** One step of the scheduled performance obligation adjustment calculation. */
public interface ScheduledPerformanceObligationAdjustmentStep {
    String describe();

    double adjust(ScheduledPerformanceObligationAdjustment item, double value);
}
