package com.acme.finance.closeops.journal.agreement;

/** Where a capped journal agreement is in its life cycle. */
public enum CappedJournalAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedJournalAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
