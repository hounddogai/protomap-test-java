package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSweepForecastRules {
    private WeightedSweepForecastRules() {}

    public static WeightedSweepForecastValidator defaultWeightedSweepForecastValidator() {
        return new WeightedSweepForecastValidator(
                new ArrayList<>(List.of(
                        new WeightedSweepForecastRequiredCodeRule("weighted sweep forecast needs this field"),
                        new WeightedSweepForecastActiveGuardRule(255),
                        new WeightedSweepForecastExpiresAtRangeRule(3600, 86400),
                        new WeightedSweepForecastWeightRangeRule(9.8, 3601.7),
                        new WeightedSweepForecastLabelLengthRule(86400))));
    }
}
