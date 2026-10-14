package com.acme.finance.taxops.nexus.template;

/** Where a capped nexus profile is in its life cycle. */
public enum CappedNexusProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedNexusProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
