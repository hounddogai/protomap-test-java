package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementRuleRules {
    private RemeasurementRuleRules() {}

    public static RemeasurementRuleValidator defaultRemeasurementRuleValidator() {
        return new RemeasurementRuleValidator(
                new ArrayList<>(List.of(
                        new RemeasurementRuleCodeLengthRule(80),
                        new RemeasurementRuleAttemptsRangeRule(255, 255),
                        new RemeasurementRuleFloorValueRangeRule(6.4, 3421.9),
                        new RemeasurementRuleAllowedCountryRule(new ArrayList<>(List.of("default", "weighted", "weighted"))))));
    }
}
