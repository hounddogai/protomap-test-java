package com.acme.finance.closeops.elimination.threshold;

/** Where a weighted elimination audit is in its life cycle. */
public enum WeightedEliminationAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedEliminationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
