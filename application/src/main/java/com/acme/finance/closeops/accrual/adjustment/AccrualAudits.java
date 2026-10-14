package com.acme.finance.closeops.accrual.adjustment;

public final class AccrualAudits {
    private AccrualAudits() {}

    /** Starts a accrual audit in status draft. */
    public static AccrualAudit newAccrualAudit(String code, String name) {
        return new AccrualAudit(code, name, "", 0.0, 0, "", 0, "", AccrualAuditStatus.DRAFT);
    }
}
