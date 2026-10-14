package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;

public final class JournalThresholds {
    private JournalThresholds() {}

    /** Starts a journal threshold in status idle. */
    public static JournalThreshold newJournalThreshold(String code, String title) {
        return new JournalThreshold(code, title, new ArrayList<>(), "", "", "", 0.0, "", JournalThresholdStatus.IDLE);
    }
}
