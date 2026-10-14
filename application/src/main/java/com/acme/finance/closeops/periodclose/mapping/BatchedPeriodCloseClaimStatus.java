package com.acme.finance.closeops.periodclose.mapping;

/** Where a batched period close claim is in its life cycle. */
public enum BatchedPeriodCloseClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedPeriodCloseClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
