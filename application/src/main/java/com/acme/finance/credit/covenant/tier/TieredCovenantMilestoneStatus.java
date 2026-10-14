package com.acme.finance.credit.covenant.tier;

/** Where a tiered covenant milestone is in its life cycle. */
public enum TieredCovenantMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredCovenantMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
