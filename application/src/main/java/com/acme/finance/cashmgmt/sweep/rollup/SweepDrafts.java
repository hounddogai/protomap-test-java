package com.acme.finance.cashmgmt.sweep.rollup;

public final class SweepDrafts {
    private SweepDrafts() {}

    /** Starts a sweep draft in status open. */
    public static SweepDraft newSweepDraft(String code, String title) {
        return new SweepDraft(code, title, "", 0, "", SweepDraftStatus.OPEN);
    }
}
