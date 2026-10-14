package com.acme.finance.regreport.validation.score;

public final class ValidationCheckpoints {
    private ValidationCheckpoints() {}

    /** Starts a validation checkpoint in status proposed. */
    public static ValidationCheckpoint newValidationCheckpoint(String code, String label) {
        return new ValidationCheckpoint(code, label, "", "", 0.0, 0.0, 0, ValidationCheckpointStatus.PROPOSED);
    }
}
