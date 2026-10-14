package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public final class ForecastBatchRules {
    private ForecastBatchRules() {}

    public static ForecastBatchValidator defaultForecastBatchValidator() {
        return new ForecastBatchValidator(
                new ArrayList<>(List.of(
                        new ForecastBatchRequiredCodeRule("forecast batch needs this field"),
                        new ForecastBatchValueDateRangeRule(16, 255),
                        new ForecastBatchSequenceRangeRule(32, 64),
                        new ForecastBatchRequiredSegmentRule("forecast batch needs this field"),
                        new ForecastBatchAllowedSegmentRule(new ArrayList<>(List.of("capped"))))));
    }
}
