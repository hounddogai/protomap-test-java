package com.acme.finance.regreport.statutoryreturn.assignment;

/** Where a statutory return mapping is in its life cycle. */
public enum StatutoryReturnMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StatutoryReturnMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
