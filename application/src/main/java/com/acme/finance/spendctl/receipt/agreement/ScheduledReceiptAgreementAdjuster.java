package com.acme.finance.spendctl.receipt.agreement;

/** One step of the scheduled receipt agreement calculation. */
public interface ScheduledReceiptAgreementAdjuster {
    String describe();

    double adjust(ScheduledReceiptAgreement item, double value);
}
