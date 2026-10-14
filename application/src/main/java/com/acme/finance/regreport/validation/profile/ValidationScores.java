package com.acme.finance.regreport.validation.profile;

public final class ValidationScores {
    private ValidationScores() {}

    /** Starts a validation score in status proposed. */
    public static ValidationScore newValidationScore(String code, String label) {
        return new ValidationScore(code, label, 0.0, false, 0.0, "", ValidationScoreStatus.PROPOSED);
    }
}
