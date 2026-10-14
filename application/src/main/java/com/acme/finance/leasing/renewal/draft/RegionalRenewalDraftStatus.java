package com.acme.finance.leasing.renewal.draft;

/** Where a regional renewal draft is in its life cycle. */
public enum RegionalRenewalDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalRenewalDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
