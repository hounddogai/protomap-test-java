package com.acme.finance.cashmgmt.cashposition.agreement;

/** One step of the scheduled cash position agreement calculation. */
public interface ScheduledCashPositionAgreementFactor {
    String describe();

    double adjust(ScheduledCashPositionAgreement item, double value);
}
