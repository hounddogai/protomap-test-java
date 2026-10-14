package com.acme.finance.revrec.billing.billingdigest;

public final class BillingAudits {
    private BillingAudits() {}

    /** Starts a billing audit in status draft. */
    public static BillingAudit newBillingAudit(String code, String name) {
        return new BillingAudit(code, name, 0.0, "", 0, 0, "", 0, "", BillingAuditStatus.DRAFT);
    }
}
