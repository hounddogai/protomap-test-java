package com.acme.finance.revrec.deferral.estimate;

/** Where a deferral estimate is in its life cycle. */
public enum DeferralEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DeferralEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
