package com.acme.finance.regreport.validation.rollup;

public final class ValidationRollups {
    private ValidationRollups() {}

    /** Starts a validation rollup in status idle. */
    public static ValidationRollup newValidationRollup(String code, String name) {
        return new ValidationRollup(code, name, 0, 0.0, 0.0, ValidationRollupStatus.IDLE);
    }
}
