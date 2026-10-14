package com.acme.finance.taxops.provision.summary;

/** Where a lenient provision cycle is in its life cycle. */
public enum LenientProvisionCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientProvisionCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
