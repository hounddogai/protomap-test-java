package com.acme.finance.taxops.nexus.target;

/** Where a legacy nexus entry is in its life cycle. */
public enum LegacyNexusEntryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyNexusEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
