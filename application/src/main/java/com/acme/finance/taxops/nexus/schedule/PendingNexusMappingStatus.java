package com.acme.finance.taxops.nexus.schedule;

/** Where a pending nexus mapping is in its life cycle. */
public enum PendingNexusMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingNexusMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
