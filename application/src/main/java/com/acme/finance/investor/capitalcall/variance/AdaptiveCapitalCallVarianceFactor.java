package com.acme.finance.investor.capitalcall.variance;

/** One step of the adaptive capital call variance calculation. */
public interface AdaptiveCapitalCallVarianceFactor {
    String describe();

    double adjust(AdaptiveCapitalCallVariance item, double value);
}
