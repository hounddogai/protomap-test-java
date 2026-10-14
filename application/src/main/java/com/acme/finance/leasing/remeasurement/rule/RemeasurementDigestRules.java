package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementDigestRules {
    private RemeasurementDigestRules() {}

    public static RemeasurementDigestValidator defaultRemeasurementDigestValidator() {
        return new RemeasurementDigestValidator(
                new ArrayList<>(List.of(
                        new RemeasurementDigestRequiredLabelRule("remeasurement digest needs an entry"),
                        new RemeasurementDigestRequiredReviewerRule("remeasurement digest needs this field"),
                        new RemeasurementDigestReviewerLengthRule(16),
                        new RemeasurementDigestStartsAtRangeRule(32, 86400),
                        new RemeasurementDigestRequiredCodeRule("remeasurement digest needs an entry"))));
    }
}
