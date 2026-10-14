package com.acme.finance.closeops.periodclose.summary;

public final class CappedPeriodCloseAudits {
    private CappedPeriodCloseAudits() {}

    /** Starts a capped period close audit in status new. */
    public static CappedPeriodCloseAudit newCappedPeriodCloseAudit(String code, String name) {
        return new CappedPeriodCloseAudit(code, name, 0, "", "", 0.0, false, 0.0, CappedPeriodCloseAuditStatus.NEW);
    }
}
