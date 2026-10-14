package com.acme.finance.investor.commitment.audit;

/** Where a default commitment audit is in its life cycle. */
public enum DefaultCommitmentAuditStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultCommitmentAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
