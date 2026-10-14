package com.acme.finance.cashmgmt.cashposition.rule;

public final class CashPositionScores {
    private CashPositionScores() {}

    /** Starts a cash position score in status requested. */
    public static CashPositionScore newCashPositionScore(String code, String label) {
        return new CashPositionScore(
                code,
                label,
                0.0,
                "",
                0.0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                0,
                CashPositionScoreStatus.REQUESTED);
    }
}
