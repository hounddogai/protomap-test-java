package com.acme.finance.spendctl.receipt.quota;

/** One step of the receipt tier calculation. */
public interface ReceiptTierFactor {
    String describe();

    double adjust(ReceiptTier item, double value);
}
