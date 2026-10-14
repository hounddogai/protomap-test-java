package com.acme.finance.closeops.journal.forecast;

/** One step of the batched journal draft calculation. */
public interface BatchedJournalDraftModifier {
    String describe();

    double adjust(BatchedJournalDraft item, double value);
}
