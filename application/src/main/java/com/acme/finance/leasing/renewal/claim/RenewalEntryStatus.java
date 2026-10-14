package com.acme.finance.leasing.renewal.claim;

/** Where a renewal entry is in its life cycle. */
public enum RenewalEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RenewalEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
