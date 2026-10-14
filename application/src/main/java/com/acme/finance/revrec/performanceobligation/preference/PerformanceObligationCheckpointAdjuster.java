package com.acme.finance.revrec.performanceobligation.preference;

/** One step of the performance obligation checkpoint calculation. */
public interface PerformanceObligationCheckpointAdjuster {
    String describe();

    double adjust(PerformanceObligationCheckpoint item, double value);
}
