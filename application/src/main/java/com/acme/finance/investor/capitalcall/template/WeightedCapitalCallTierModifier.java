package com.acme.finance.investor.capitalcall.template;

/** One step of the weighted capital call tier calculation. */
public interface WeightedCapitalCallTierModifier {
    String describe();

    double adjust(WeightedCapitalCallTier item, double value);
}
