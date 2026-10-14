package com.acme.finance.closeops.journal.threshold;

/** One step of the journal notice calculation. */
public interface JournalNoticeStep {
    String describe();

    double adjust(JournalNotice item, double value);
}
