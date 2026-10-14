package com.acme.finance.credit.creditline.milestone;

/** One step of the credit line rule calculation. */
public interface CreditLineRuleAdjuster {
    String describe();

    double adjust(CreditLineRule item, double value);
}
