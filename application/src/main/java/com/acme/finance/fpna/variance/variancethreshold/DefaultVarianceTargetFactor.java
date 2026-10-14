package com.acme.finance.fpna.variance.variancethreshold;

/** One step of the default variance target calculation. */
public interface DefaultVarianceTargetFactor {
    String describe();

    double adjust(DefaultVarianceTarget item, double value);
}
