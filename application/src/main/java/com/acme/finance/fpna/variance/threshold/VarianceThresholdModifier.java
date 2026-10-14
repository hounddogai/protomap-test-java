package com.acme.finance.fpna.variance.threshold;

/** One step of the variance threshold calculation. */
public interface VarianceThresholdModifier {
    String describe();

    double adjust(VarianceThreshold item, double value);
}
