package com.acme.finance.regreport.filing.snapshot;

/** Where a batched filing audit is in its life cycle. */
public enum BatchedFilingAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedFilingAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
