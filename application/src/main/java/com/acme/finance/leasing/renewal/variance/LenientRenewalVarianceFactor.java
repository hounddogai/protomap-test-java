package com.acme.finance.leasing.renewal.variance;

/** One step of the lenient renewal variance calculation. */
public interface LenientRenewalVarianceFactor {
    String describe();

    double adjust(LenientRenewalVariance item, double value);
}
