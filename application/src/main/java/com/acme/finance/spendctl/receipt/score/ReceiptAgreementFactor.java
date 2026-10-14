package com.acme.finance.spendctl.receipt.score;

/** One step of the receipt agreement calculation. */
public interface ReceiptAgreementFactor {
    String describe();

    double adjust(ReceiptAgreement item, double value);
}
