package com.acme.finance.closeops.journal.mapping;

public final class JournalMappings {
    private JournalMappings() {}

    /** Starts a journal mapping in status idle. */
    public static JournalMapping newJournalMapping(String code, String title) {
        return new JournalMapping(code, title, "", 0, 0.0, "", "", 0, "", "", JournalMappingStatus.IDLE);
    }
}
