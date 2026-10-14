package com.acme.finance.fpna.allocation.window;

public final class CappedAllocationDrafts {
    private CappedAllocationDrafts() {}

    /** Starts a capped allocation draft in status requested. */
    public static CappedAllocationDraft newCappedAllocationDraft(String code, String title) {
        return new CappedAllocationDraft(code, title, 0, 0.0, 0.0, "", "", CappedAllocationDraftStatus.REQUESTED);
    }
}
