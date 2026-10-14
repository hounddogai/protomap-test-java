package com.acme.finance.closeops.journal.reservation;

/** One step of the regional journal draft calculation. */
public interface RegionalJournalDraftStep {
    String describe();

    double adjust(RegionalJournalDraft item, double value);
}
