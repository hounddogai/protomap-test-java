package com.acme.finance.taxops.taxreturn.profile;

/** One step of the tax return budget calculation. */
public interface TaxReturnBudgetAdjuster {
    String describe();

    double adjust(TaxReturnBudget item, double value);
}
