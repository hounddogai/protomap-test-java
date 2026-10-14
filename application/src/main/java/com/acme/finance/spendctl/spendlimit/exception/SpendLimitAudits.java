package com.acme.finance.spendctl.spendlimit.exception;

public final class SpendLimitAudits {
    private SpendLimitAudits() {}

    /** Starts a spend limit audit in status open. */
    public static SpendLimitAudit newSpendLimitAudit(String code, String label) {
        return new SpendLimitAudit(code, label, "", 0, 0.0, 0.0, 0, "", "", 0, SpendLimitAuditStatus.OPEN);
    }
}
