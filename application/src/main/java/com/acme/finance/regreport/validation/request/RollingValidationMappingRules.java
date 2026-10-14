package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public final class RollingValidationMappingRules {
    private RollingValidationMappingRules() {}

    public static RollingValidationMappingValidator defaultRollingValidationMappingValidator() {
        return new RollingValidationMappingValidator(
                new ArrayList<>(List.of(
                        new RollingValidationMappingCodePrefixRule("OPS"),
                        new RollingValidationMappingAllowedNotesRule(new ArrayList<>(List.of("primary", "seasonal"))),
                        new RollingValidationMappingRequiredLabelRule("rolling validation mapping needs an entry"),
                        new RollingValidationMappingNotesLengthRule(3600),
                        new RollingValidationMappingRequiredNotesRule("rolling validation mapping needs this field"))));
    }
}
