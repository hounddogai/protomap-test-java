package com.acme.finance.credit.covenant.notice;

/** Where a tiered covenant claim is in its life cycle. */
public enum TieredCovenantClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredCovenantClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
