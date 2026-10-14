package com.acme.finance.fpna.variance.variancethreshold;

/** One step of the legacy variance claim calculation. */
public interface LegacyVarianceClaimFactor {
    String describe();

    double adjust(LegacyVarianceClaim item, double value);
}
