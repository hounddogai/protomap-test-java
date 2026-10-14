package com.acme.finance.spendctl.receipt.review;

/** One step of the adaptive receipt claim calculation. */
public interface AdaptiveReceiptClaimFactor {
    String describe();

    double adjust(AdaptiveReceiptClaim item, double value);
}
