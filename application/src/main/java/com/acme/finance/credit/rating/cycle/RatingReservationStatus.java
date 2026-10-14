package com.acme.finance.credit.rating.cycle;

/** Where a rating reservation is in its life cycle. */
public enum RatingReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RatingReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
