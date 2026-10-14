package com.acme.finance.regreport.validation.digest;

public final class ValidationSchedules {
    private ValidationSchedules() {}

    /** Starts a validation schedule in status proposed. */
    public static ValidationSchedule newValidationSchedule(String code, String label) {
        return new ValidationSchedule(
                code,
                label,
                "",
                0.0,
                "",
                "",
                false,
                0,
                0,
                0,
                0.0,
                ValidationScheduleStatus.PROPOSED);
    }
}
