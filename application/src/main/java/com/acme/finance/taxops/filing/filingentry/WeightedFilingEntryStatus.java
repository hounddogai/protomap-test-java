package com.acme.finance.taxops.filing.filingentry;

/** Where a weighted filing entry is in its life cycle. */
public enum WeightedFilingEntryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedFilingEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
