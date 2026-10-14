package com.acme.finance.fpna.allocation.slot;

public final class AllocationDrafts {
    private AllocationDrafts() {}

    /** Starts a allocation draft in status planned. */
    public static AllocationDraft newAllocationDraft(String code, String label) {
        return new AllocationDraft(code, label, "", "", "", 0, AllocationDraftStatus.PLANNED);
    }
}
