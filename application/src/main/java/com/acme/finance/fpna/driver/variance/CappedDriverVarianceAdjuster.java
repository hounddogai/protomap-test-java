package com.acme.finance.fpna.driver.variance;

/** One step of the capped driver variance calculation. */
public interface CappedDriverVarianceAdjuster {
    String describe();

    double adjust(CappedDriverVariance item, double value);
}
