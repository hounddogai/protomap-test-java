package com.acme.finance.spendctl.purchasecard.claim;

public final class ManualPurchaseCardTemplates {
    private ManualPurchaseCardTemplates() {}

    /** Starts a manual purchase card template in status new. */
    public static ManualPurchaseCardTemplate newManualPurchaseCardTemplate(String code, String label) {
        return new ManualPurchaseCardTemplate(
                code,
                label,
                "",
                "",
                0.0,
                "",
                0,
                0,
                0.0,
                ManualPurchaseCardTemplateStatus.NEW);
    }
}
