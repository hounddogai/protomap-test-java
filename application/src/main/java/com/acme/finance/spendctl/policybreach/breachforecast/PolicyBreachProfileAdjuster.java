package com.acme.finance.spendctl.policybreach.breachforecast;

/** One step of the policy breach profile calculation. */
public interface PolicyBreachProfileAdjuster {
    String describe();

    double adjust(PolicyBreachProfile item, double value);
}
