package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedForecastSegmentRules {
    private WeightedForecastSegmentRules() {}

    public static WeightedForecastSegmentValidator defaultWeightedForecastSegmentValidator() {
        return new WeightedForecastSegmentValidator(
                new ArrayList<>(List.of(
                        new WeightedForecastSegmentArchivedGuardRule(6.4),
                        new WeightedForecastSegmentCodeLengthRule(255),
                        new WeightedForecastSegmentRequiredCodeRule("weighted forecast segment needs an entry"),
                        new WeightedForecastSegmentCeilingRangeRule(3.5, 1349.2),
                        new WeightedForecastSegmentLabelLengthRule(120))));
    }
}
