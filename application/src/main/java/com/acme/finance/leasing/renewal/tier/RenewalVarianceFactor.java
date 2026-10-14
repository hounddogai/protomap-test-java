package com.acme.finance.leasing.renewal.tier;

/** One step of the renewal variance calculation. */
public interface RenewalVarianceFactor {
    String describe();

    double adjust(RenewalVariance item, double value);
}
