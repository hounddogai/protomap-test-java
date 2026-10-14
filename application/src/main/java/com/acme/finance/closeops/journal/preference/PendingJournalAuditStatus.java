package com.acme.finance.closeops.journal.preference;

/** Where a pending journal audit is in its life cycle. */
public enum PendingJournalAuditStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingJournalAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
