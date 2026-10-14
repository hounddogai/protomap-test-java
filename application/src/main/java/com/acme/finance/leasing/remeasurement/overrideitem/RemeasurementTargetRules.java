package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementTargetRules {
    private RemeasurementTargetRules() {}

    public static RemeasurementTargetValidator defaultRemeasurementTargetValidator() {
        return new RemeasurementTargetValidator(
                new ArrayList<>(List.of(
                        new RemeasurementTargetExpiresAtRangeRule(80, 255),
                        new RemeasurementTargetCodePrefixRule("X"),
                        new RemeasurementTargetCodeLengthRule(16),
                        new RemeasurementTargetAllowedDescriptionRule(new ArrayList<>()),
                        new RemeasurementTargetMinimumRangeRule(2.2, 2534.5),
                        new RemeasurementTargetTitleLengthRule(120))));
    }
}
