package com.acme.finance.credit.creditline.slot;

/** One step of the pending credit line agreement calculation. */
public interface PendingCreditLineAgreementFactor {
    String describe();

    double adjust(PendingCreditLineAgreement item, double value);
}
