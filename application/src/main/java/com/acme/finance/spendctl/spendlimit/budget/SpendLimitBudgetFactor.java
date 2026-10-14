package com.acme.finance.spendctl.spendlimit.budget;

/** One step of the spend limit budget calculation. */
public interface SpendLimitBudgetFactor {
    String describe();

    double adjust(SpendLimitBudget item, double value);
}
