package com.acme.finance.investor.capitalcall.milestone;

/** Where a capital call batch is in its life cycle. */
public enum CapitalCallBatchStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CapitalCallBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
