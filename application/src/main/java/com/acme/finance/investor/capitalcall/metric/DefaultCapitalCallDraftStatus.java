package com.acme.finance.investor.capitalcall.metric;

/** Where a default capital call draft is in its life cycle. */
public enum DefaultCapitalCallDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultCapitalCallDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
