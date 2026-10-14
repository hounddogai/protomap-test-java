package com.acme.finance.closeops.consolidation.digest;

/** Where a consolidation entry is in its life cycle. */
public enum ConsolidationEntryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ConsolidationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
