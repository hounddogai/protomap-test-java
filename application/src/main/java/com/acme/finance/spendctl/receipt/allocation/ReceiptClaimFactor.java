package com.acme.finance.spendctl.receipt.allocation;

/** One step of the receipt claim calculation. */
public interface ReceiptClaimFactor {
    String describe();

    double adjust(ReceiptClaim item, double value);
}
