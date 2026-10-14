package com.acme.finance.credit.creditline.budget;

/** One step of the default credit line budget calculation. */
public interface DefaultCreditLineBudgetFactor {
    String describe();

    double adjust(DefaultCreditLineBudget item, double value);
}
