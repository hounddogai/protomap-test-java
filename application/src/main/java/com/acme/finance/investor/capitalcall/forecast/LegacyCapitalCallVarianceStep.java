package com.acme.finance.investor.capitalcall.forecast;

/** One step of the legacy capital call variance calculation. */
public interface LegacyCapitalCallVarianceStep {
    String describe();

    double adjust(LegacyCapitalCallVariance item, double value);
}
