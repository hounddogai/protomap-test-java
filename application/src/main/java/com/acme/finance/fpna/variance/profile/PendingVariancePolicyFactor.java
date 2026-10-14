package com.acme.finance.fpna.variance.profile;

/** One step of the pending variance policy calculation. */
public interface PendingVariancePolicyFactor {
    String describe();

    double adjust(PendingVariancePolicy item, double value);
}
