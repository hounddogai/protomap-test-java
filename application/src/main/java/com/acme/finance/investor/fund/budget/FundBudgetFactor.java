package com.acme.finance.investor.fund.budget;

/** One step of the fund budget calculation. */
public interface FundBudgetFactor {
    String describe();

    double adjust(FundBudget item, double value);
}
