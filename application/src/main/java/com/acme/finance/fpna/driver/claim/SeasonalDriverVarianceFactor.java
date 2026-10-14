package com.acme.finance.fpna.driver.claim;

/** One step of the seasonal driver variance calculation. */
public interface SeasonalDriverVarianceFactor {
    String describe();

    double adjust(SeasonalDriverVariance item, double value);
}
