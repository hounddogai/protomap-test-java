package com.acme.finance.cashmgmt.cashposition.positiondraft;

public final class GlobalCashPositionDrafts {
    private GlobalCashPositionDrafts() {}

    /** Starts a global cash position draft in status created. */
    public static GlobalCashPositionDraft newGlobalCashPositionDraft(String code, String label) {
        return new GlobalCashPositionDraft(
                code,
                label,
                "",
                0,
                "",
                "",
                0.0,
                "",
                0,
                false,
                "",
                GlobalCashPositionDraftStatus.CREATED);
    }
}
