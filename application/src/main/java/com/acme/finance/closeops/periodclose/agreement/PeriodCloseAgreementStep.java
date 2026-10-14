package com.acme.finance.closeops.periodclose.agreement;

/** One step of the period close agreement calculation. */
public interface PeriodCloseAgreementStep {
    String describe();

    double adjust(PeriodCloseAgreement item, double value);
}
