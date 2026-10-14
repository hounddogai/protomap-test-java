package com.acme.finance.investor.commitment.proposal;

/** Where a default commitment forecast is in its life cycle. */
public enum DefaultCommitmentForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultCommitmentForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
