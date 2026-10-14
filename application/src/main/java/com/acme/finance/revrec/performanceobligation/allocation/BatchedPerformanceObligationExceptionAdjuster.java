package com.acme.finance.revrec.performanceobligation.allocation;

/** One step of the batched performance obligation exception calculation. */
public interface BatchedPerformanceObligationExceptionAdjuster {
    String describe();

    double adjust(BatchedPerformanceObligationException item, double value);
}
