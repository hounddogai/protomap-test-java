package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;

public final class ValidationExceptions {
    private ValidationExceptions() {}

    /** Starts a validation exception in status open. */
    public static ValidationException newValidationException(String code, String label) {
        return new ValidationException(
                code,
                label,
                "",
                0.0,
                false,
                0.0,
                new ArrayList<>(),
                "",
                "",
                ValidationExceptionStatus.OPEN);
    }
}
