package com.acme.finance.spendctl.receipt.rollingreceiptquota;

public final class FallbackReceiptQuotas {
    private FallbackReceiptQuotas() {}

    /** Starts a fallback receipt quota in status draft. */
    public static FallbackReceiptQuota newFallbackReceiptQuota(String code, String name) {
        return new FallbackReceiptQuota(
                code,
                name,
                "",
                "",
                "",
                "",
                "",
                0,
                "",
                "",
                "",
                FallbackReceiptQuotaStatus.DRAFT);
    }
}
