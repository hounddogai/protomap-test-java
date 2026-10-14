package com.acme.finance.closeops.accrual.score;

public final class StrictAccrualDrafts {
    private StrictAccrualDrafts() {}

    /** Starts a strict accrual draft in status draft. */
    public static StrictAccrualDraft newStrictAccrualDraft(String code, String name) {
        return new StrictAccrualDraft(code, name, "", 0, 0.0, 0, "", "", "", StrictAccrualDraftStatus.DRAFT);
    }
}
