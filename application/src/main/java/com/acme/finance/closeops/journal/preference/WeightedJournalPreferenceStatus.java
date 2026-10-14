package com.acme.finance.closeops.journal.preference;

/** Where a weighted journal preference is in its life cycle. */
public enum WeightedJournalPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedJournalPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
