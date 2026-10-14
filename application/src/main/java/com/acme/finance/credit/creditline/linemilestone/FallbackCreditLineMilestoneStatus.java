package com.acme.finance.credit.creditline.linemilestone;

/** Where a fallback credit line milestone is in its life cycle. */
public enum FallbackCreditLineMilestoneStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackCreditLineMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
