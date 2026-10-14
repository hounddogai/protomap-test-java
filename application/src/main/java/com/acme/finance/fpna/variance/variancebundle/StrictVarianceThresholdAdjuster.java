package com.acme.finance.fpna.variance.variancebundle;

/** One step of the strict variance threshold calculation. */
public interface StrictVarianceThresholdAdjuster {
    String describe();

    double adjust(StrictVarianceThreshold item, double value);
}
