package com.acme.finance.closeops.journal.score;

/** Where a journal score is in its life cycle. */
public enum JournalScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    JournalScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
