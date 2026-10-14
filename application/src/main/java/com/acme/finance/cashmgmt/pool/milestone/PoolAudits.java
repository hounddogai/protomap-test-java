package com.acme.finance.cashmgmt.pool.milestone;

public final class PoolAudits {
    private PoolAudits() {}

    /** Starts a pool audit in status created. */
    public static PoolAudit newPoolAudit(String code, String label) {
        return new PoolAudit(code, label, 0.0, "", "", false, "", 0, 0, "", 0, PoolAuditStatus.CREATED);
    }
}
