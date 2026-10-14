package com.acme.finance.regreport.validation.digest;

public final class ValidationPreferences {
    private ValidationPreferences() {}

    /** Starts a validation preference in status proposed. */
    public static ValidationPreference newValidationPreference(String code, String label) {
        return new ValidationPreference(code, label, 0, 0.0, "", ValidationPreferenceStatus.PROPOSED);
    }
}
