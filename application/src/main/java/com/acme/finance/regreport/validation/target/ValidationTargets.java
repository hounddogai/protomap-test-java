package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;

public final class ValidationTargets {
    private ValidationTargets() {}

    /** Starts a validation target in status created. */
    public static ValidationTarget newValidationTarget(String code, String label) {
        return new ValidationTarget(
                code,
                label,
                0,
                "",
                0.0,
                "",
                new ArrayList<>(),
                0.0,
                ValidationTargetStatus.CREATED);
    }
}
