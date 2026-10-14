package com.acme.finance.spendctl.purchasecard.milestone;

public final class PurchaseCardAgreements {
    private PurchaseCardAgreements() {}

    /** Starts a purchase card agreement in status draft. */
    public static PurchaseCardAgreement newPurchaseCardAgreement(String code, String label) {
        return new PurchaseCardAgreement(code, label, false, 0.0, "", 0, 0, "", 0, PurchaseCardAgreementStatus.DRAFT);
    }
}
