package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastCheckpointRules {
    private WeightedForecastCheckpointRules() {}

    public static WeightedForecastCheckpointValidator defaultWeightedForecastCheckpointValidator() {
        return new WeightedForecastCheckpointValidator(
                new ArrayList<>(List.of(
                        new WeightedForecastCheckpointRequiredPhoneRule("weighted forecast checkpoint needs a value"),
                        new WeightedForecastCheckpointRateRangeRule(7.0, 4515.0),
                        new WeightedForecastCheckpointAttemptsRangeRule(120, 3600),
                        new WeightedForecastCheckpointRequiredLabelRule("weighted forecast checkpoint needs an entry"))));
    }
}
