package com.acme.finance.investor.capitalcall.forecast;

/** One step of the capital call override calculation. */
public interface CapitalCallOverrideAdjuster {
    String describe();

    double adjust(CapitalCallOverride item, double value);
}
