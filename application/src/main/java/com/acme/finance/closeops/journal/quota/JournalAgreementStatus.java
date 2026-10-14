package com.acme.finance.closeops.journal.quota;

/** Where a journal agreement is in its life cycle. */
public enum JournalAgreementStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    JournalAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
