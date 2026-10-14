package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

/** One step of the batched performance obligation target calculation. */
public interface BatchedPerformanceObligationTargetFactor {
    String describe();

    double adjust(BatchedPerformanceObligationTarget item, double value);
}
