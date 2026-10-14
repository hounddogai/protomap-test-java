package com.acme.finance.spendctl.purchasecard.cardquota;

public final class GlobalPurchaseCardQuotas {
    private GlobalPurchaseCardQuotas() {}

    /** Starts a global purchase card quota in status new. */
    public static GlobalPurchaseCardQuota newGlobalPurchaseCardQuota(String code, String name) {
        return new GlobalPurchaseCardQuota(
                code,
                name,
                "",
                0,
                0.0,
                0.0,
                0,
                0,
                "",
                0.0,
                GlobalPurchaseCardQuotaStatus.NEW);
    }
}
