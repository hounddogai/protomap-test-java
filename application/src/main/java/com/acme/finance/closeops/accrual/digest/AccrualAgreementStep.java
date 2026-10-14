package com.acme.finance.closeops.accrual.digest;

/** One step of the accrual agreement calculation. */
public interface AccrualAgreementStep {
    String describe();

    double adjust(AccrualAgreement item, double value);
}
