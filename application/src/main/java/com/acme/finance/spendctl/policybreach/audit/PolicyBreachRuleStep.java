package com.acme.finance.spendctl.policybreach.audit;

/** One step of the policy breach rule calculation. */
public interface PolicyBreachRuleStep {
    String describe();

    double adjust(PolicyBreachRule item, double value);
}
