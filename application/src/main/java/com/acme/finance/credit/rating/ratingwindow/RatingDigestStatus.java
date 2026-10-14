package com.acme.finance.credit.rating.ratingwindow;

/** Where a rating digest is in its life cycle. */
public enum RatingDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RatingDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
