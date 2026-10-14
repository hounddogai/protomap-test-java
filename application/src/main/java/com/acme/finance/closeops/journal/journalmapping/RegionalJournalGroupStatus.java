package com.acme.finance.closeops.journal.journalmapping;

/** Where a regional journal group is in its life cycle. */
public enum RegionalJournalGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalJournalGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
