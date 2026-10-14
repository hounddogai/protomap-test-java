package com.acme.finance.regreport.validation.group;

import java.util.HashMap;

public final class ValidationGroups {
    private ValidationGroups() {}

    /** Starts a validation group in status proposed. */
    public static ValidationGroup newValidationGroup(String code, String name) {
        return new ValidationGroup(code, name, new HashMap<>(), 0.0, false, ValidationGroupStatus.PROPOSED);
    }
}
