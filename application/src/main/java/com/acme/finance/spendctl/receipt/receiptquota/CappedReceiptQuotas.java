package com.acme.finance.spendctl.receipt.receiptquota;

public final class CappedReceiptQuotas {
    private CappedReceiptQuotas() {}

    /** Starts a capped receipt quota in status proposed. */
    public static CappedReceiptQuota newCappedReceiptQuota(String code, String name) {
        return new CappedReceiptQuota(code, name, 0, 0.0, false, CappedReceiptQuotaStatus.PROPOSED);
    }
}
