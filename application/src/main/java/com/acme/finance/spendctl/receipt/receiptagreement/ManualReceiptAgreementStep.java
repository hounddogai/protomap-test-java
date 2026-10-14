package com.acme.finance.spendctl.receipt.receiptagreement;

/** One step of the manual receipt agreement calculation. */
public interface ManualReceiptAgreementStep {
    String describe();

    double adjust(ManualReceiptAgreement item, double value);
}
