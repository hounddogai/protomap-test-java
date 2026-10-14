package com.acme.finance.closeops.journal.metric;

/** One step of the journal draft calculation. */
public interface JournalDraftFactor {
    String describe();

    double adjust(JournalDraft item, double value);
}
