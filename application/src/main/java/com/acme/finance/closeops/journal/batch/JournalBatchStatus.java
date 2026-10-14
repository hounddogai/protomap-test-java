package com.acme.finance.closeops.journal.batch;

/** Where a journal batch is in its life cycle. */
public enum JournalBatchStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    JournalBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
