package com.acme.finance.closeops.consolidation.review;

/** Where a consolidation review is in its life cycle. */
public enum ConsolidationReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ConsolidationReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
