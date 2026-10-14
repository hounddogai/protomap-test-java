package com.acme.finance.credit.rating.ratingwindow;

/** Where a lenient rating window is in its life cycle. */
public enum LenientRatingWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientRatingWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
