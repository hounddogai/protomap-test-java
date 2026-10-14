package com.acme.finance.fpna.variance.variancegroup;

/** One step of the primary variance group calculation. */
public interface PrimaryVarianceGroupAdjuster {
    String describe();

    double adjust(PrimaryVarianceGroup item, double value);
}
