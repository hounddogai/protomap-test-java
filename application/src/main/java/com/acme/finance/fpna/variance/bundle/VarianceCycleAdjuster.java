package com.acme.finance.fpna.variance.bundle;

/** One step of the variance cycle calculation. */
public interface VarianceCycleAdjuster {
    String describe();

    double adjust(VarianceCycle item, double value);
}
