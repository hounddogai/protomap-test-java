package com.acme.finance.closeops.journal.baseline;

public final class GlobalJournalAllocations {
    private GlobalJournalAllocations() {}

    /** Starts a global journal allocation in status planned. */
    public static GlobalJournalAllocation newGlobalJournalAllocation(String code, String title) {
        return new GlobalJournalAllocation(
                code,
                title,
                0,
                0.0,
                0,
                "",
                0,
                "",
                "",
                "",
                GlobalJournalAllocationStatus.PLANNED);
    }
}
