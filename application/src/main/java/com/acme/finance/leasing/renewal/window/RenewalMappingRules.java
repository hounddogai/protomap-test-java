package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public final class RenewalMappingRules {
    private RenewalMappingRules() {}

    public static RenewalMappingValidator defaultRenewalMappingValidator() {
        return new RenewalMappingValidator(
                new ArrayList<>(List.of(
                        new RenewalMappingRequiredNotesRule("renewal mapping needs a value"),
                        new RenewalMappingCodeLengthRule(80),
                        new RenewalMappingNotesLengthRule(86400))));
    }
}
