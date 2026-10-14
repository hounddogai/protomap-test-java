package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastBatchRules {
    private WeightedForecastBatchRules() {}

    public static WeightedForecastBatchValidator defaultWeightedForecastBatchValidator() {
        return new WeightedForecastBatchValidator(
                new ArrayList<>(List.of(
                        new WeightedForecastBatchCreatedAtRangeRule(80, 3600),
                        new WeightedForecastBatchCodePrefixRule("Q"),
                        new WeightedForecastBatchRequiredChannelRule("weighted forecast batch needs an entry"),
                        new WeightedForecastBatchChannelLengthRule(32))));
    }
}
