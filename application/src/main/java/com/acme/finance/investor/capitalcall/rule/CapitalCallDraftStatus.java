package com.acme.finance.investor.capitalcall.rule;

/** Where a capital call draft is in its life cycle. */
public enum CapitalCallDraftStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CapitalCallDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
