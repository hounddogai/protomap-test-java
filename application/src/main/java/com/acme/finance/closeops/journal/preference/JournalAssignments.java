package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;

public final class JournalAssignments {
    private JournalAssignments() {}

    /** Starts a journal assignment in status created. */
    public static JournalAssignment newJournalAssignment(String code, String title) {
        return new JournalAssignment(
                code,
                title,
                0.0,
                false,
                "",
                new ArrayList<>(),
                0,
                0.0,
                0.0,
                JournalAssignmentStatus.CREATED);
    }
}
