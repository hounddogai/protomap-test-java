package com.acme.finance.investor.capitalcall.estimate;

/** One step of the capital call variance calculation. */
public interface CapitalCallVarianceAdjuster {
    String describe();

    double adjust(CapitalCallVariance item, double value);
}
