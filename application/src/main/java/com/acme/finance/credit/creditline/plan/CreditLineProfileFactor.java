package com.acme.finance.credit.creditline.plan;

/** One step of the credit line profile calculation. */
public interface CreditLineProfileFactor {
    String describe();

    double adjust(CreditLineProfile item, double value);
}
