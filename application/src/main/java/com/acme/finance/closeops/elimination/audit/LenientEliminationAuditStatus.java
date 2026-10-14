package com.acme.finance.closeops.elimination.audit;

/** Where a lenient elimination audit is in its life cycle. */
public enum LenientEliminationAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientEliminationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
