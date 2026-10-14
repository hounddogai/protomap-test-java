package com.acme.finance.investor.capitalcall.tier;

/** One step of the capital call tier calculation. */
public interface CapitalCallTierStep {
    String describe();

    double adjust(CapitalCallTier item, double value);
}
