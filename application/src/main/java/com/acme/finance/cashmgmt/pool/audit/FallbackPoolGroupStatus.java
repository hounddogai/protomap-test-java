package com.acme.finance.cashmgmt.pool.audit;

/** Where a fallback pool group is in its life cycle. */
public enum FallbackPoolGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackPoolGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
