package com.acme.finance.fpna.variance.profile;

/** One step of the adaptive variance profile calculation. */
public interface AdaptiveVarianceProfileStep {
    String describe();

    double adjust(AdaptiveVarianceProfile item, double value);
}
