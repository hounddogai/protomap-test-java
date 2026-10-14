package com.acme.finance.closeops.journal.target;

/** One step of the pending journal digest calculation. */
public interface PendingJournalDigestStep {
    String describe();

    double adjust(PendingJournalDigest item, double value);
}
