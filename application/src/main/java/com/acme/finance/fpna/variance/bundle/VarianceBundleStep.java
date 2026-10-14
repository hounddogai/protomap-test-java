package com.acme.finance.fpna.variance.bundle;

/** One step of the variance bundle calculation. */
public interface VarianceBundleStep {
    String describe();

    double adjust(VarianceBundle item, double value);
}
