package com.acme.finance.credit.covenant.rule;

/** Where a covenant entry is in its life cycle. */
public enum CovenantEntryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CovenantEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
