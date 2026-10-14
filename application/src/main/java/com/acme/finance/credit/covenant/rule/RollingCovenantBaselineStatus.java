package com.acme.finance.credit.covenant.rule;

/** Where a rolling covenant baseline is in its life cycle. */
public enum RollingCovenantBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingCovenantBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
