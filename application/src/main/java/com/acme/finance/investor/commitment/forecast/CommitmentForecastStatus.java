package com.acme.finance.investor.commitment.forecast;

/** Where a commitment forecast is in its life cycle. */
public enum CommitmentForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CommitmentForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
