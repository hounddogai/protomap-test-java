package com.acme.finance.spendctl.policybreach.breachmetric;

/** One step of the policy breach budget calculation. */
public interface PolicyBreachBudgetFactor {
    String describe();

    double adjust(PolicyBreachBudget item, double value);
}
