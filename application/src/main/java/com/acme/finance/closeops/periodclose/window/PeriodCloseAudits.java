package com.acme.finance.closeops.periodclose.window;

public final class PeriodCloseAudits {
    private PeriodCloseAudits() {}

    /** Starts a period close audit in status new. */
    public static PeriodCloseAudit newPeriodCloseAudit(String code, String name) {
        return new PeriodCloseAudit(code, name, "", 0.0, 0.0, "", "", 0, PeriodCloseAuditStatus.NEW);
    }
}
