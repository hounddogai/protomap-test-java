package com.acme.finance.credit.covenant.claim;

/** Where a covenant record is in its life cycle. */
public enum CovenantRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CovenantRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
