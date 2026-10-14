package com.acme.finance.taxops.withholding.withholdingreview;

/** Where a weighted withholding request is in its life cycle. */
public enum WeightedWithholdingRequestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedWithholdingRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
