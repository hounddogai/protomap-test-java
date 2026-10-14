package com.acme.finance.cashmgmt.cashposition.rule;

public final class CashPositionAudits {
    private CashPositionAudits() {}

    /** Starts a cash position audit in status proposed. */
    public static CashPositionAudit newCashPositionAudit(String code, String name) {
        return new CashPositionAudit(code, name, 0.0, "", 0.0, false, "", 0, 0.0, "", CashPositionAuditStatus.PROPOSED);
    }
}
