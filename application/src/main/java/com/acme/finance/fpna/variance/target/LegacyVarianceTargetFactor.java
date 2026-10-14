package com.acme.finance.fpna.variance.target;

/** One step of the legacy variance target calculation. */
public interface LegacyVarianceTargetFactor {
    String describe();

    double adjust(LegacyVarianceTarget item, double value);
}
