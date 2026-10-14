package com.acme.finance.spendctl.purchasecard.quota;

public final class PurchaseCardQuotas {
    private PurchaseCardQuotas() {}

    /** Starts a purchase card quota in status planned. */
    public static PurchaseCardQuota newPurchaseCardQuota(String code, String label) {
        return new PurchaseCardQuota(code, label, 0, "", 0, PurchaseCardQuotaStatus.PLANNED);
    }
}
