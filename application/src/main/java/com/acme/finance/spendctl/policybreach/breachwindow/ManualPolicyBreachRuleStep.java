package com.acme.finance.spendctl.policybreach.breachwindow;

/** One step of the manual policy breach rule calculation. */
public interface ManualPolicyBreachRuleStep {
    String describe();

    double adjust(ManualPolicyBreachRule item, double value);
}
