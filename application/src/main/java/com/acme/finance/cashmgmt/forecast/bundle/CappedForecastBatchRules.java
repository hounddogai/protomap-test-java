package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public final class CappedForecastBatchRules {
    private CappedForecastBatchRules() {}

    public static CappedForecastBatchValidator defaultCappedForecastBatchValidator() {
        return new CappedForecastBatchValidator(
                new ArrayList<>(List.of(
                        new CappedForecastBatchTagsLimitRule(80, new ArrayList<>(List.of("default", "lenient", "fallback"))),
                        new CappedForecastBatchCodePrefixRule("ACM"),
                        new CappedForecastBatchLimitRangeRule(64, 120),
                        new CappedForecastBatchNameLengthRule(16),
                        new CappedForecastBatchReviewerLengthRule(1000),
                        new CappedForecastBatchFxRateRangeRule(9.5, 3317.0))));
    }
}
