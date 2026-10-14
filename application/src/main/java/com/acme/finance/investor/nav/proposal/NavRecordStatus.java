package com.acme.finance.investor.nav.proposal;

/** Where a nav record is in its life cycle. */
public enum NavRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    NavRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
