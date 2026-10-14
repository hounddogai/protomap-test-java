package com.acme.finance.credit.covenant.tier;

/** Where a capped covenant cycle is in its life cycle. */
public enum CappedCovenantCycleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedCovenantCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
