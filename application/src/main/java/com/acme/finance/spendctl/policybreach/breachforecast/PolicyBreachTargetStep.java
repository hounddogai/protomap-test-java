package com.acme.finance.spendctl.policybreach.breachforecast;

/** One step of the policy breach target calculation. */
public interface PolicyBreachTargetStep {
    String describe();

    double adjust(PolicyBreachTarget item, double value);
}
