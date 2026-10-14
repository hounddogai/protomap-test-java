package com.acme.finance.regreport.validation.mapping;

import java.util.HashMap;

public final class ValidationOverrides {
    private ValidationOverrides() {}

    /** Starts a validation override in status created. */
    public static ValidationOverride newValidationOverride(String code, String name) {
        return new ValidationOverride(code, name, 0, 0, new HashMap<>(), ValidationOverrideStatus.CREATED);
    }
}
