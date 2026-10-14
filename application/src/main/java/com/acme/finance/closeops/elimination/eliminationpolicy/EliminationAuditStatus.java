package com.acme.finance.closeops.elimination.eliminationpolicy;

/** Where a elimination audit is in its life cycle. */
public enum EliminationAuditStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    EliminationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
