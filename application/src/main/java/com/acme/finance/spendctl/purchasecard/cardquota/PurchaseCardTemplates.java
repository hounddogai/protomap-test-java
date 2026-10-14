package com.acme.finance.spendctl.purchasecard.cardquota;

public final class PurchaseCardTemplates {
    private PurchaseCardTemplates() {}

    /** Starts a purchase card template in status planned. */
    public static PurchaseCardTemplate newPurchaseCardTemplate(String code, String label) {
        return new PurchaseCardTemplate(code, label, 0.0, 0.0, 0, "", "", "", "", PurchaseCardTemplateStatus.PLANNED);
    }
}
