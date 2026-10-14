package com.acme.finance.cashmgmt.pool.audit;

/** Where a rolling pool audit is in its life cycle. */
public enum RollingPoolAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingPoolAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
