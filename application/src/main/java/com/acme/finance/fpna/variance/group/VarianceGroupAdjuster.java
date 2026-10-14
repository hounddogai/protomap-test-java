package com.acme.finance.fpna.variance.group;

/** One step of the variance group calculation. */
public interface VarianceGroupAdjuster {
    String describe();

    double adjust(VarianceGroup item, double value);
}
