package com.acme.finance.investor.capitalcall.metric;

/** Where a default capital call notice is in its life cycle. */
public enum DefaultCapitalCallNoticeStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultCapitalCallNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
