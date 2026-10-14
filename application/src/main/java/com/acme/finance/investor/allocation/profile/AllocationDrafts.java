package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;

public final class AllocationDrafts {
    private AllocationDrafts() {}

    /** Starts a allocation draft in status draft. */
    public static AllocationDraft newAllocationDraft(String code, String label) {
        return new AllocationDraft(code, label, "", new ArrayList<>(), 0.0, 0, "", 0, 0.0, AllocationDraftStatus.DRAFT);
    }
}
