package com.acme.finance.closeops.journal.journalpolicy;

public final class JournalTemplates {
    private JournalTemplates() {}

    /** Starts a journal template in status draft. */
    public static JournalTemplate newJournalTemplate(String code, String name) {
        return new JournalTemplate(code, name, 0.0, 0.0, 0, 0.0, 0, 0, 0, 0.0, JournalTemplateStatus.DRAFT);
    }
}
