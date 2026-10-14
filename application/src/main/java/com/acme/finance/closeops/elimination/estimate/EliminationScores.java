package com.acme.finance.closeops.elimination.estimate;

public final class EliminationScores {
    private EliminationScores() {}

    /** Starts a elimination score in status created. */
    public static EliminationScore newEliminationScore(String code, String title) {
        return new EliminationScore(code, title, 0.0, 0.0, "", 0, "", EliminationScoreStatus.CREATED);
    }
}
