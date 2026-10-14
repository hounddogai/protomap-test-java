package com.acme.finance.leasing.renewal.entry;

/** Where a weighted renewal entry is in its life cycle. */
public enum WeightedRenewalEntryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedRenewalEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
