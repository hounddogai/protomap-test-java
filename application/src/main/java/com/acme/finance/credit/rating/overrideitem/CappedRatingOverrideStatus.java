package com.acme.finance.credit.rating.overrideitem;

/** Where a capped rating override is in its life cycle. */
public enum CappedRatingOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedRatingOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
