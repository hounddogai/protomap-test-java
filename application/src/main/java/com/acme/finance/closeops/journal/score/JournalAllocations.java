package com.acme.finance.closeops.journal.score;

public final class JournalAllocations {
    private JournalAllocations() {}

    /** Starts a journal allocation in status proposed. */
    public static JournalAllocation newJournalAllocation(String code, String name) {
        return new JournalAllocation(code, name, 0.0, 0, "", 0, "", 0.0, 0, JournalAllocationStatus.PROPOSED);
    }
}
