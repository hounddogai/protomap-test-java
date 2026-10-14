package com.acme.finance.credit.creditline.budget;

/** One step of the credit line agreement calculation. */
public interface CreditLineAgreementAdjuster {
    String describe();

    double adjust(CreditLineAgreement item, double value);
}
