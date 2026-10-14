package com.acme.finance.revrec.billing.template;

public final class PendingBillingTemplates {
    private PendingBillingTemplates() {}

    /** Starts a pending billing template in status created. */
    public static PendingBillingTemplate newPendingBillingTemplate(String code, String title) {
        return new PendingBillingTemplate(code, title, 0, "", "", 0, PendingBillingTemplateStatus.CREATED);
    }
}
