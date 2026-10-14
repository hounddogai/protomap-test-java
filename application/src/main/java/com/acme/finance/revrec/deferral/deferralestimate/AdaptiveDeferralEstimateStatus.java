package com.acme.finance.revrec.deferral.deferralestimate;

/** Where a adaptive deferral estimate is in its life cycle. */
public enum AdaptiveDeferralEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveDeferralEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
