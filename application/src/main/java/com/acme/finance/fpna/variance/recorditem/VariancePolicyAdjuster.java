package com.acme.finance.fpna.variance.recorditem;

/** One step of the variance policy calculation. */
public interface VariancePolicyAdjuster {
    String describe();

    double adjust(VariancePolicy item, double value);
}
