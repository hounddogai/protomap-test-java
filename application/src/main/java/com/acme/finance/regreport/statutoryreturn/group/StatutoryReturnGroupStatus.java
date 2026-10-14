package com.acme.finance.regreport.statutoryreturn.group;

/** Where a statutory return group is in its life cycle. */
public enum StatutoryReturnGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StatutoryReturnGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
