package com.acme.finance.closeops.journal.batch;

public final class JournalBatches {
    private JournalBatches() {}

    /** Starts a journal batch in status idle. */
    public static JournalBatch newJournalBatch(String code, String title) {
        return new JournalBatch(code, title, 0, 0, "", 0.0, JournalBatchStatus.IDLE);
    }
}
