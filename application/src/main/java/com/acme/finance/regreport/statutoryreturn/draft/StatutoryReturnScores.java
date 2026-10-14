package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.HashMap;

public final class StatutoryReturnScores {
    private StatutoryReturnScores() {}

    /** Starts a statutory return score in status proposed. */
    public static StatutoryReturnScore newStatutoryReturnScore(String code, String label) {
        return new StatutoryReturnScore(code, label, 0.0, 0, 0, new HashMap<>(), StatutoryReturnScoreStatus.PROPOSED);
    }
}
