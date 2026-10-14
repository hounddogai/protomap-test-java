package com.acme.finance.closeops.journal.milestone;

public final class JournalMilestones {
    private JournalMilestones() {}

    /** Starts a journal milestone in status created. */
    public static JournalMilestone newJournalMilestone(String code, String name) {
        return new JournalMilestone(code, name, "", 0.0, 0.0, JournalMilestoneStatus.CREATED);
    }
}
