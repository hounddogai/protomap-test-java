package com.acme.finance.taxops.taxreturn.review;

/** Where a strict tax return review is in its life cycle. */
public enum StrictTaxReturnReviewStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictTaxReturnReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
