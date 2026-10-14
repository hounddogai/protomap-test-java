package com.acme.finance.credit.covenant.mapping;

/** Where a covenant checkpoint is in its life cycle. */
public enum CovenantCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CovenantCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
