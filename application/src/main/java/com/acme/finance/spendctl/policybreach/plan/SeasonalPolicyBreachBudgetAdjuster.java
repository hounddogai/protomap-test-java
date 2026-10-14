package com.acme.finance.spendctl.policybreach.plan;

/** One step of the seasonal policy breach budget calculation. */
public interface SeasonalPolicyBreachBudgetAdjuster {
    String describe();

    double adjust(SeasonalPolicyBreachBudget item, double value);
}
