package com.acme.finance.closeops.journal.threshold;

public final class JournalNotices {
    private JournalNotices() {}

    /** Starts a journal notice in status draft. */
    public static JournalNotice newJournalNotice(String code, String title) {
        return new JournalNotice(code, title, 0.0, false, 0.0, false, 0, "", JournalNoticeStatus.DRAFT);
    }
}
