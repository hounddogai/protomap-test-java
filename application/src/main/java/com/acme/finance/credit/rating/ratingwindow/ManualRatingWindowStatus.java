package com.acme.finance.credit.rating.ratingwindow;

/** Where a manual rating window is in its life cycle. */
public enum ManualRatingWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualRatingWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
