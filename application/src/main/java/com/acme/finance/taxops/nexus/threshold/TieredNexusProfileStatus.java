package com.acme.finance.taxops.nexus.threshold;

/** Where a tiered nexus profile is in its life cycle. */
public enum TieredNexusProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TieredNexusProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
