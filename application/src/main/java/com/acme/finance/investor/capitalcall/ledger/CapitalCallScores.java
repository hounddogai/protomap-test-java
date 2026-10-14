package com.acme.finance.investor.capitalcall.ledger;

public final class CapitalCallScores {
    private CapitalCallScores() {}

    /** Starts a capital call score in status requested. */
    public static CapitalCallScore newCapitalCallScore(String code, String title) {
        return new CapitalCallScore(
                code,
                title,
                "",
                0.0,
                false,
                "",
                "",
                false,
                0,
                "",
                "",
                CapitalCallScoreStatus.REQUESTED);
    }
}
