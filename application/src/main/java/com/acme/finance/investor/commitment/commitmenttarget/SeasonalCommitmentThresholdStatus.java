package com.acme.finance.investor.commitment.commitmenttarget;

/** Where a seasonal commitment threshold is in its life cycle. */
public enum SeasonalCommitmentThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalCommitmentThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
