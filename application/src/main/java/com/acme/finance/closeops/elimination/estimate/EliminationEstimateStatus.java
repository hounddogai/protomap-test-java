package com.acme.finance.closeops.elimination.estimate;

/** Where a elimination estimate is in its life cycle. */
public enum EliminationEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    EliminationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
