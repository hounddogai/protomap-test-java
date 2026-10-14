package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.HashMap;

public final class CashPositionDrafts {
    private CashPositionDrafts() {}

    /** Starts a cash position draft in status new. */
    public static CashPositionDraft newCashPositionDraft(String code, String title) {
        return new CashPositionDraft(
                code,
                title,
                0,
                0.0,
                false,
                "",
                false,
                0.0,
                0.0,
                new HashMap<>(),
                CashPositionDraftStatus.NEW);
    }
}
