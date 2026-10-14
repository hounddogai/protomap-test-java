package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementOverrideRules {
    private RemeasurementOverrideRules() {}

    public static RemeasurementOverrideValidator defaultRemeasurementOverrideValidator() {
        return new RemeasurementOverrideValidator(
                new ArrayList<>(List.of(
                        new RemeasurementOverrideAllowedCodeRule(new ArrayList<>(List.of("default", "regional", "fallback"))),
                        new RemeasurementOverrideTitleLengthRule(86400),
                        new RemeasurementOverrideRequiredTitleRule("remeasurement override needs this field"),
                        new RemeasurementOverrideTenorDaysRangeRule(16, 64),
                        new RemeasurementOverrideInterestRateRangeRule(0.5, 2846.2))));
    }
}
