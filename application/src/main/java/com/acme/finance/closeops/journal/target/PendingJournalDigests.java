package com.acme.finance.closeops.journal.target;

public final class PendingJournalDigests {
    private PendingJournalDigests() {}

    /** Starts a pending journal digest in status created. */
    public static PendingJournalDigest newPendingJournalDigest(String code, String label) {
        return new PendingJournalDigest(code, label, "", 0, "", 0.0, PendingJournalDigestStatus.CREATED);
    }
}
