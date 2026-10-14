package com.acme.finance.regreport.validation.profile;

import java.util.HashMap;

public final class ValidationAssignments {
    private ValidationAssignments() {}

    /** Starts a validation assignment in status open. */
    public static ValidationAssignment newValidationAssignment(String code, String name) {
        return new ValidationAssignment(code, name, "", 0, 0, new HashMap<>(), "", ValidationAssignmentStatus.OPEN);
    }
}
