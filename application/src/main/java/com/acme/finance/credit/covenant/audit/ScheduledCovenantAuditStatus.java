package com.acme.finance.credit.covenant.audit;

/** Where a scheduled covenant audit is in its life cycle. */
public enum ScheduledCovenantAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledCovenantAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
