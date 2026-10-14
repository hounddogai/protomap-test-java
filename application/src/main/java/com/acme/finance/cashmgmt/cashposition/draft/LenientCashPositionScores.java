package com.acme.finance.cashmgmt.cashposition.draft;

public final class LenientCashPositionScores {
    private LenientCashPositionScores() {}

    /** Starts a lenient cash position score in status idle. */
    public static LenientCashPositionScore newLenientCashPositionScore(String code, String title) {
        return new LenientCashPositionScore(code, title, 0.0, 0.0, 0, 0, 0, LenientCashPositionScoreStatus.IDLE);
    }
}
