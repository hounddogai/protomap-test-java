package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementForecastRules {
    private RemeasurementForecastRules() {}

    public static RemeasurementForecastValidator defaultRemeasurementForecastValidator() {
        return new RemeasurementForecastValidator(
                new ArrayList<>(List.of(
                        new RemeasurementForecastTitleLengthRule(120),
                        new RemeasurementForecastRequiredRegionRule("remeasurement forecast needs an entry"),
                        new RemeasurementForecastRequiredCodeRule("remeasurement forecast needs this field"),
                        new RemeasurementForecastRequiredTitleRule("remeasurement forecast needs an entry"),
                        new RemeasurementForecastCodePrefixRule("ACM"),
                        new RemeasurementForecastRateRangeRule(7.8, 2810.0))));
    }
}
