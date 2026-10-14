package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementPreferenceRules {
    private RemeasurementPreferenceRules() {}

    public static RemeasurementPreferenceValidator defaultRemeasurementPreferenceValidator() {
        return new RemeasurementPreferenceValidator(
                new ArrayList<>(List.of(
                        new RemeasurementPreferenceRequiredCodeRule("remeasurement preference needs this field"),
                        new RemeasurementPreferenceAllowedReviewerRule(
                                new ArrayList<>(List.of("scheduled", "strict", "rolling"))),
                        new RemeasurementPreferenceRequiredLedgerCodeRule("remeasurement preference needs a value"),
                        new RemeasurementPreferenceCodeLengthRule(120),
                        new RemeasurementPreferenceRequiredTitleRule("remeasurement preference needs an entry"),
                        new RemeasurementPreferenceCostRangeRule(9.8, 4256.1))));
    }
}
