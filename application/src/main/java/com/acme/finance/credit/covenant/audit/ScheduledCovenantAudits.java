package com.acme.finance.credit.covenant.audit;

public final class ScheduledCovenantAudits {
    private ScheduledCovenantAudits() {}

    /** Starts a scheduled covenant audit in status proposed. */
    public static ScheduledCovenantAudit newScheduledCovenantAudit(String code, String label) {
        return new ScheduledCovenantAudit(code, label, 0, 0, 0, 0.0, 0.0, "", ScheduledCovenantAuditStatus.PROPOSED);
    }
}
