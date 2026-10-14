package com.acme.finance.closeops.journal.schedule;

/** One step of the legacy journal draft calculation. */
public interface LegacyJournalDraftFactor {
    String describe();

    double adjust(LegacyJournalDraft item, double value);
}
