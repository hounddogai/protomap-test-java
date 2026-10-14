package com.acme.finance.investor.allocation.metric;

public final class FallbackAllocationDrafts {
    private FallbackAllocationDrafts() {}

    /** Starts a fallback allocation draft in status open. */
    public static FallbackAllocationDraft newFallbackAllocationDraft(String code, String title) {
        return new FallbackAllocationDraft(code, title, 0, false, 0.0, FallbackAllocationDraftStatus.OPEN);
    }
}
