package com.acme.finance.leasing.renewal.review;

/** Where a renewal review is in its life cycle. */
public enum RenewalReviewStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RenewalReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
