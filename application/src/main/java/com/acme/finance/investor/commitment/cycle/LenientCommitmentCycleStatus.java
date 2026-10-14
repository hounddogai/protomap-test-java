package com.acme.finance.investor.commitment.cycle;

/** Where a lenient commitment cycle is in its life cycle. */
public enum LenientCommitmentCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientCommitmentCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
