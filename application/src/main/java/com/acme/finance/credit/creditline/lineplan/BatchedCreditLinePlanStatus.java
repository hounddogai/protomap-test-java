package com.acme.finance.credit.creditline.lineplan;

/** Where a batched credit line plan is in its life cycle. */
public enum BatchedCreditLinePlanStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedCreditLinePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
