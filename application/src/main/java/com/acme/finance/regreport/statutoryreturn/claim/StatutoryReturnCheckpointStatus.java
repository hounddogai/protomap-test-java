package com.acme.finance.regreport.statutoryreturn.claim;

/** Where a statutory return checkpoint is in its life cycle. */
public enum StatutoryReturnCheckpointStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StatutoryReturnCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
