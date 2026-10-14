package com.acme.finance.closeops.consolidation.request;

/** Where a consolidation exception is in its life cycle. */
public enum ConsolidationExceptionStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ConsolidationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
