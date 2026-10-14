package com.acme.finance.credit.limitbreach.recorditem;

public final class LimitBreachDrafts {
    private LimitBreachDrafts() {}

    /** Starts a limit breach draft in status proposed. */
    public static LimitBreachDraft newLimitBreachDraft(String code, String title) {
        return new LimitBreachDraft(code, title, 0.0, 0.0, "", 0, 0, LimitBreachDraftStatus.PROPOSED);
    }
}
