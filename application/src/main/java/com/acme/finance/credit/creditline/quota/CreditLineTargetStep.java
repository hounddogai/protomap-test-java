package com.acme.finance.credit.creditline.quota;

/** One step of the credit line target calculation. */
public interface CreditLineTargetStep {
    String describe();

    double adjust(CreditLineTarget item, double value);
}
