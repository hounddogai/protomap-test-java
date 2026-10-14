package com.acme.finance.fpna.variance.variancethreshold;

/** One step of the scheduled variance threshold calculation. */
public interface ScheduledVarianceThresholdStep {
    String describe();

    double adjust(ScheduledVarianceThreshold item, double value);
}
