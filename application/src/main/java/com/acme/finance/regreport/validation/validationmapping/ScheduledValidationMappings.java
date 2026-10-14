package com.acme.finance.regreport.validation.validationmapping;

public final class ScheduledValidationMappings {
    private ScheduledValidationMappings() {}

    /** Starts a scheduled validation mapping in status requested. */
    public static ScheduledValidationMapping newScheduledValidationMapping(String code, String label) {
        return new ScheduledValidationMapping(code, label, 0, 0, 0.0, ScheduledValidationMappingStatus.REQUESTED);
    }
}
