package com.acme.finance.taxops.nexus.score;

/** Where a nexus score is in its life cycle. */
public enum NexusScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    NexusScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
