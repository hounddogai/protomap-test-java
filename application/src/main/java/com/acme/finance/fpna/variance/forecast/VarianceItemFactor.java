package com.acme.finance.fpna.variance.forecast;

/** One step of the variance item calculation. */
public interface VarianceItemFactor {
    String describe();

    double adjust(VarianceItem item, double value);
}
