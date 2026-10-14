package com.acme.finance.closeops.journal.metric;

public final class JournalAudits {
    private JournalAudits() {}

    /** Starts a journal audit in status draft. */
    public static JournalAudit newJournalAudit(String code, String title) {
        return new JournalAudit(code, title, "", "", 0, 0.0, 0, JournalAuditStatus.DRAFT);
    }
}
