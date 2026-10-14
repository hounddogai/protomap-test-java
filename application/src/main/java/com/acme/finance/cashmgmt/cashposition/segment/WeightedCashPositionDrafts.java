package com.acme.finance.cashmgmt.cashposition.segment;

public final class WeightedCashPositionDrafts {
    private WeightedCashPositionDrafts() {}

    /** Starts a weighted cash position draft in status requested. */
    public static WeightedCashPositionDraft newWeightedCashPositionDraft(String code, String name) {
        return new WeightedCashPositionDraft(
                code,
                name,
                0,
                0,
                false,
                0,
                "",
                0.0,
                "",
                WeightedCashPositionDraftStatus.REQUESTED);
    }
}
