package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public final class LegacyValidationThresholdRules {
    private LegacyValidationThresholdRules() {}

    public static LegacyValidationThresholdValidator defaultLegacyValidationThresholdValidator() {
        return new LegacyValidationThresholdValidator(
                new ArrayList<>(List.of(
                        new LegacyValidationThresholdCodePrefixRule("OPS"),
                        new LegacyValidationThresholdRequiredGlAccountRule("legacy validation threshold needs a value"),
                        new LegacyValidationThresholdGlAccountLengthRule(64),
                        new LegacyValidationThresholdPinnedGuardRule(4.4),
                        new LegacyValidationThresholdCodeLengthRule(1000))));
    }
}
