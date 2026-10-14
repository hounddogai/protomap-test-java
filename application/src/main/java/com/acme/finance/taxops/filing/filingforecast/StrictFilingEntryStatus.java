package com.acme.finance.taxops.filing.filingforecast;

/** Where a strict filing entry is in its life cycle. */
public enum StrictFilingEntryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictFilingEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
