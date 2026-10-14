package com.acme.finance.closeops.journal.baseline;

public final class JournalRequests {
    private JournalRequests() {}

    /** Starts a journal request in status draft. */
    public static JournalRequest newJournalRequest(String code, String title) {
        return new JournalRequest(code, title, "", "", 0.0, "", 0.0, false, JournalRequestStatus.DRAFT);
    }
}
