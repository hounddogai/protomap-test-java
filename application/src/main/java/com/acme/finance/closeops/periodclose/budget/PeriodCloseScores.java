package com.acme.finance.closeops.periodclose.budget;

public final class PeriodCloseScores {
    private PeriodCloseScores() {}

    /** Starts a period close score in status draft. */
    public static PeriodCloseScore newPeriodCloseScore(String code, String name) {
        return new PeriodCloseScore(code, name, 0, 0, false, 0.0, PeriodCloseScoreStatus.DRAFT);
    }
}
