package com.acme.finance.investor.capitalcall.manifest;

/** Where a capital call notice is in its life cycle. */
public enum CapitalCallNoticeStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CapitalCallNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
