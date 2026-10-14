package com.acme.finance.revrec.performanceobligation.metric;

/** One step of the batched performance obligation cycle calculation. */
public interface BatchedPerformanceObligationCycleModifier {
    String describe();

    double adjust(BatchedPerformanceObligationCycle item, double value);
}
