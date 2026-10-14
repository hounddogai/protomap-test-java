package com.acme.finance.closeops.accrual.tier;

/** One step of the accrual budget calculation. */
public interface AccrualBudgetFactor {
    String describe();

    double adjust(AccrualBudget item, double value);
}
