package com.acme.finance.spendctl.receipt.quota;

public final class ReceiptQuotas {
    private ReceiptQuotas() {}

    /** Starts a receipt quota in status open. */
    public static ReceiptQuota newReceiptQuota(String code, String label) {
        return new ReceiptQuota(code, label, 0.0, 0, 0, 0, "", "", ReceiptQuotaStatus.OPEN);
    }
}
