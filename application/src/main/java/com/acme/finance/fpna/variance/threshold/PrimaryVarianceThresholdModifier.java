package com.acme.finance.fpna.variance.threshold;

/** One step of the primary variance threshold calculation. */
public interface PrimaryVarianceThresholdModifier {
    String describe();

    double adjust(PrimaryVarianceThreshold item, double value);
}
