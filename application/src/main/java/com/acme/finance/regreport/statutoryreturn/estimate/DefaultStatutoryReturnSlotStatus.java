package com.acme.finance.regreport.statutoryreturn.estimate;

/** Where a default statutory return slot is in its life cycle. */
public enum DefaultStatutoryReturnSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultStatutoryReturnSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
