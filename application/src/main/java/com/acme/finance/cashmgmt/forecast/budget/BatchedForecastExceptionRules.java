package com.acme.finance.cashmgmt.forecast.budget;

import java.util.ArrayList;
import java.util.List;

public final class BatchedForecastExceptionRules {
    private BatchedForecastExceptionRules() {}

    public static BatchedForecastExceptionValidator defaultBatchedForecastExceptionValidator() {
        return new BatchedForecastExceptionValidator(
                new ArrayList<>(List.of(
                        new BatchedForecastExceptionStartsAtRangeRule(16, 120),
                        new BatchedForecastExceptionChecksumLengthRule(80),
                        new BatchedForecastExceptionRequiredRegionRule("batched forecast exception needs an entry"),
                        new BatchedForecastExceptionRequiredNameRule("batched forecast exception needs this field"),
                        new BatchedForecastExceptionCodePrefixRule("ACM"),
                        new BatchedForecastExceptionDiscountRangeRule(2.9, 4408.2))));
    }
}
