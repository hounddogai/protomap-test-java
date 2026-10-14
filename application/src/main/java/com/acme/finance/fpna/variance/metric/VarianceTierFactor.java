package com.acme.finance.fpna.variance.metric;

/** One step of the variance tier calculation. */
public interface VarianceTierFactor {
    String describe();

    double adjust(VarianceTier item, double value);
}
