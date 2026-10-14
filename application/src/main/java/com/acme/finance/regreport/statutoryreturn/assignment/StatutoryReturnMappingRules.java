package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnMappingRules {
    private StatutoryReturnMappingRules() {}

    public static StatutoryReturnMappingValidator defaultStatutoryReturnMappingValidator() {
        return new StatutoryReturnMappingValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnMappingCodePrefixRule("Q"),
                        new StatutoryReturnMappingRequiredTimezoneRule("statutory return mapping needs an entry"),
                        new StatutoryReturnMappingRequiredLabelRule("statutory return mapping needs a value"),
                        new StatutoryReturnMappingAllowedLabelRule(new ArrayList<>()))));
    }
}
