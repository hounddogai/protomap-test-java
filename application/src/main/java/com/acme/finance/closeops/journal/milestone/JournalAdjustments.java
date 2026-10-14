package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;

public final class JournalAdjustments {
    private JournalAdjustments() {}

    /** Starts a journal adjustment in status open. */
    public static JournalAdjustment newJournalAdjustment(String code, String label) {
        return new JournalAdjustment(
                code,
                label,
                0.0,
                new ArrayList<>(),
                "",
                0.0,
                "",
                false,
                0,
                "",
                false,
                JournalAdjustmentStatus.OPEN);
    }
}
