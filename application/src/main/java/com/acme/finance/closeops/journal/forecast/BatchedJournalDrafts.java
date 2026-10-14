package com.acme.finance.closeops.journal.forecast;

public final class BatchedJournalDrafts {
    private BatchedJournalDrafts() {}

    /** Starts a batched journal draft in status created. */
    public static BatchedJournalDraft newBatchedJournalDraft(String code, String name) {
        return new BatchedJournalDraft(code, name, 0, 0, 0.0, 0.0, 0, 0.0, "", 0.0, BatchedJournalDraftStatus.CREATED);
    }
}
