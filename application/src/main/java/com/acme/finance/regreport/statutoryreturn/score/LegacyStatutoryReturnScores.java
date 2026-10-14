package com.acme.finance.regreport.statutoryreturn.score;

import java.util.HashMap;

public final class LegacyStatutoryReturnScores {
    private LegacyStatutoryReturnScores() {}

    /** Starts a legacy statutory return score in status new. */
    public static LegacyStatutoryReturnScore newLegacyStatutoryReturnScore(String code, String label) {
        return new LegacyStatutoryReturnScore(
                code,
                label,
                0,
                new HashMap<>(),
                0.0,
                "",
                "",
                "",
                LegacyStatutoryReturnScoreStatus.NEW);
    }
}
