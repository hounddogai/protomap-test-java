package com.acme.finance.credit.rating.request;

/** Where a fallback rating baseline is in its life cycle. */
public enum FallbackRatingBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackRatingBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
