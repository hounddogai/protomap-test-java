package com.acme.finance.fpna.variance.cycle;

/** One step of the variance rollup calculation. */
public interface VarianceRollupStep {
    String describe();

    double adjust(VarianceRollup item, double value);
}
