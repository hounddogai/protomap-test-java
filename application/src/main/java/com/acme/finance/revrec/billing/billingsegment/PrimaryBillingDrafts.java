package com.acme.finance.revrec.billing.billingsegment;

public final class PrimaryBillingDrafts {
    private PrimaryBillingDrafts() {}

    /** Starts a primary billing draft in status draft. */
    public static PrimaryBillingDraft newPrimaryBillingDraft(String code, String title) {
        return new PrimaryBillingDraft(code, title, 0, "", 0, 0.0, 0.0, 0.0, PrimaryBillingDraftStatus.DRAFT);
    }
}
