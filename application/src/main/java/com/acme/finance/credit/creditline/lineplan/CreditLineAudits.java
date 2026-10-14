package com.acme.finance.credit.creditline.lineplan;

public final class CreditLineAudits {
    private CreditLineAudits() {}

    /** Starts a credit line audit in status open. */
    public static CreditLineAudit newCreditLineAudit(String code, String label) {
        return new CreditLineAudit(code, label, false, 0.0, 0.0, CreditLineAuditStatus.OPEN);
    }
}
