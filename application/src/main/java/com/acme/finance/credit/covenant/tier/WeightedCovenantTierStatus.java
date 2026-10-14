package com.acme.finance.credit.covenant.tier;

/** Where a weighted covenant tier is in its life cycle. */
public enum WeightedCovenantTierStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedCovenantTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
