package com.acme.finance.taxops.taxreturn.window;

/** Where a tax return review is in its life cycle. */
public enum TaxReturnReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxReturnReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
