package com.acme.finance.credit.rating.target;

/** Where a capped rating plan is in its life cycle. */
public enum CappedRatingPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedRatingPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
