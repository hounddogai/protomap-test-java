package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;

public final class ValidationTiers {
    private ValidationTiers() {}

    /** Starts a validation tier in status proposed. */
    public static ValidationTier newValidationTier(String code, String name) {
        return new ValidationTier(code, name, 0, "", 0.0, 0, "", new ArrayList<>(), 0, ValidationTierStatus.PROPOSED);
    }
}
