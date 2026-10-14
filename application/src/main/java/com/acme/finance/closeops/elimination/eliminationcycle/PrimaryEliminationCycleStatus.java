package com.acme.finance.closeops.elimination.eliminationcycle;

/** Where a primary elimination cycle is in its life cycle. */
public enum PrimaryEliminationCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryEliminationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
