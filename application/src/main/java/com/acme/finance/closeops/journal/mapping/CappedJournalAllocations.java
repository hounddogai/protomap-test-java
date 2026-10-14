package com.acme.finance.closeops.journal.mapping;

public final class CappedJournalAllocations {
    private CappedJournalAllocations() {}

    /** Starts a capped journal allocation in status new. */
    public static CappedJournalAllocation newCappedJournalAllocation(String code, String name) {
        return new CappedJournalAllocation(code, name, "", "", 0, CappedJournalAllocationStatus.NEW);
    }
}
