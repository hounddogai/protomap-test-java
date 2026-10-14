package com.acme.finance.spendctl.receipt.rollingreceiptquota;

/** One step of the fallback receipt quota calculation. */
public interface FallbackReceiptQuotaAdjuster {
    String describe();

    double adjust(FallbackReceiptQuota item, double value);
}
