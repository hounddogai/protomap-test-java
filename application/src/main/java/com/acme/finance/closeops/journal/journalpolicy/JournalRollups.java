package com.acme.finance.closeops.journal.journalpolicy;

import java.util.HashMap;

public final class JournalRollups {
    private JournalRollups() {}

    /** Starts a journal rollup in status new. */
    public static JournalRollup newJournalRollup(String code, String title) {
        return new JournalRollup(code, title, 0.0, 0, 0, new HashMap<>(), "", "", 0.0, "", JournalRollupStatus.NEW);
    }
}
