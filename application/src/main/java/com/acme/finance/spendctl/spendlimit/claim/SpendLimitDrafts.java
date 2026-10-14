package com.acme.finance.spendctl.spendlimit.claim;

public final class SpendLimitDrafts {
    private SpendLimitDrafts() {}

    /** Starts a spend limit draft in status new. */
    public static SpendLimitDraft newSpendLimitDraft(String code, String title) {
        return new SpendLimitDraft(code, title, 0, 0.0, 0.0, 0.0, SpendLimitDraftStatus.NEW);
    }
}
