package com.acme.finance.credit.creditline.linegroup;

/** One step of the credit line budget calculation. */
public interface CreditLineBudgetFactor {
    String describe();

    double adjust(CreditLineBudget item, double value);
}
