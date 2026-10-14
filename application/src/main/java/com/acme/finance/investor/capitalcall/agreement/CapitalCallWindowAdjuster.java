package com.acme.finance.investor.capitalcall.agreement;

/** One step of the capital call window calculation. */
public interface CapitalCallWindowAdjuster {
    String describe();

    double adjust(CapitalCallWindow item, double value);
}
