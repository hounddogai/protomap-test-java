package com.acme.finance.closeops.journal.agreement;

/** One step of the journal digest calculation. */
public interface JournalDigestFactor {
    String describe();

    double adjust(JournalDigest item, double value);
}
