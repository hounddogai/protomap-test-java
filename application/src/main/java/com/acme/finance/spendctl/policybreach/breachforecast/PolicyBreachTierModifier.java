package com.acme.finance.spendctl.policybreach.breachforecast;

/** One step of the policy breach tier calculation. */
public interface PolicyBreachTierModifier {
    String describe();

    double adjust(PolicyBreachTier item, double value);
}
