package com.acme.finance.credit.covenant.claim;

/** Where a covenant bundle is in its life cycle. */
public enum CovenantBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CovenantBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
