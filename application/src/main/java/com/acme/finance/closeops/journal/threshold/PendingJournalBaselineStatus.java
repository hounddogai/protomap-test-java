package com.acme.finance.closeops.journal.threshold;

/** Where a pending journal baseline is in its life cycle. */
public enum PendingJournalBaselineStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingJournalBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
