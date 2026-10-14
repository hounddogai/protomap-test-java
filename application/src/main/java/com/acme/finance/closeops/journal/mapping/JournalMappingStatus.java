package com.acme.finance.closeops.journal.mapping;

/** Where a journal mapping is in its life cycle. */
public enum JournalMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    JournalMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
