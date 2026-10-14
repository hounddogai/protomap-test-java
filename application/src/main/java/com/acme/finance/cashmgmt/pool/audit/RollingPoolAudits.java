package com.acme.finance.cashmgmt.pool.audit;

public final class RollingPoolAudits {
    private RollingPoolAudits() {}

    /** Starts a rolling pool audit in status proposed. */
    public static RollingPoolAudit newRollingPoolAudit(String code, String label) {
        return new RollingPoolAudit(code, label, 0.0, "", "", 0, 0, RollingPoolAuditStatus.PROPOSED);
    }
}
