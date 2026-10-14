package com.acme.finance.credit.covenant.mapping;

/** Where a covenant request is in its life cycle. */
public enum CovenantRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CovenantRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
