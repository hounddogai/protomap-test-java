package com.acme.finance.regreport.validation.request;

public final class RollingValidationMappings {
    private RollingValidationMappings() {}

    /** Starts a rolling validation mapping in status draft. */
    public static RollingValidationMapping newRollingValidationMapping(String code, String label) {
        return new RollingValidationMapping(code, label, 0, 0.0, "", RollingValidationMappingStatus.DRAFT);
    }
}
