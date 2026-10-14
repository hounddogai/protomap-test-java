package com.acme.finance.credit.rating.budget;

/** Where a primary rating plan is in its life cycle. */
public enum PrimaryRatingPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryRatingPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
