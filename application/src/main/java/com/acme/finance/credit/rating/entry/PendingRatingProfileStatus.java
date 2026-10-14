package com.acme.finance.credit.rating.entry;

/** Where a pending rating profile is in its life cycle. */
public enum PendingRatingProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingRatingProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
