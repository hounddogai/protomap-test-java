package com.acme.finance.credit.rating.ratingwindow;

/** Where a adaptive rating record is in its life cycle. */
public enum AdaptiveRatingRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveRatingRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
