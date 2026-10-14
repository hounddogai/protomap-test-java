package com.acme.finance.fpna.variance.baseline;

/** One step of the variance baseline calculation. */
public interface VarianceBaselineAdjuster {
    String describe();

    double adjust(VarianceBaseline item, double value);
}
