package com.acme.finance.spendctl.receipt.quota;

/** One step of the receipt quota calculation. */
public interface ReceiptQuotaStep {
    String describe();

    double adjust(ReceiptQuota item, double value);
}
