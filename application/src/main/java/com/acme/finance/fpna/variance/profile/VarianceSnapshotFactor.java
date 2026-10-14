package com.acme.finance.fpna.variance.profile;

/** One step of the variance snapshot calculation. */
public interface VarianceSnapshotFactor {
    String describe();

    double adjust(VarianceSnapshot item, double value);
}
