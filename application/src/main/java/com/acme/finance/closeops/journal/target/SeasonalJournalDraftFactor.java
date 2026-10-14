package com.acme.finance.closeops.journal.target;

/** One step of the seasonal journal draft calculation. */
public interface SeasonalJournalDraftFactor {
    String describe();

    double adjust(SeasonalJournalDraft item, double value);
}
