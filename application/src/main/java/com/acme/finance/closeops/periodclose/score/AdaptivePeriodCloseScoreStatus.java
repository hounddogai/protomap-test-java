package com.acme.finance.closeops.periodclose.score;

/** Where a adaptive period close score is in its life cycle. */
public enum AdaptivePeriodCloseScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptivePeriodCloseScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
