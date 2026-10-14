package com.acme.finance.regreport.validation.score;

public final class StrictValidationScores {
    private StrictValidationScores() {}

    /** Starts a strict validation score in status created. */
    public static StrictValidationScore newStrictValidationScore(String code, String title) {
        return new StrictValidationScore(code, title, "", "", false, "", 0.0, StrictValidationScoreStatus.CREATED);
    }
}
