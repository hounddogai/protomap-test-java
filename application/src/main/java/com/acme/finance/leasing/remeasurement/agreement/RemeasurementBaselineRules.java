package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementBaselineRules {
    private RemeasurementBaselineRules() {}

    public static RemeasurementBaselineValidator defaultRemeasurementBaselineValidator() {
        return new RemeasurementBaselineValidator(
                new ArrayList<>(List.of(
                        new RemeasurementBaselineInterestRateRangeRule(5.5, 2064.7),
                        new RemeasurementBaselineApprovedGuardRule(4.3),
                        new RemeasurementBaselineCodePrefixRule("Q"))));
    }
}
