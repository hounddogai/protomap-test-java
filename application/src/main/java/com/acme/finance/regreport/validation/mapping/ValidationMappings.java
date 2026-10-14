package com.acme.finance.regreport.validation.mapping;

public final class ValidationMappings {
    private ValidationMappings() {}

    /** Starts a validation mapping in status requested. */
    public static ValidationMapping newValidationMapping(String code, String label) {
        return new ValidationMapping(code, label, 0.0, "", 0, "", 0.0, ValidationMappingStatus.REQUESTED);
    }
}
