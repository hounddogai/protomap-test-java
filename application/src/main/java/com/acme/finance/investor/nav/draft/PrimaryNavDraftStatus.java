package com.acme.finance.investor.nav.draft;

/** Where a primary nav draft is in its life cycle. */
public enum PrimaryNavDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryNavDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
