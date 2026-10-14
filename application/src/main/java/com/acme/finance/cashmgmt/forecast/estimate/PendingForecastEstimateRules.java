package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public final class PendingForecastEstimateRules {
    private PendingForecastEstimateRules() {}

    public static PendingForecastEstimateValidator defaultPendingForecastEstimateValidator() {
        return new PendingForecastEstimateValidator(
                new ArrayList<>(List.of(
                        new PendingForecastEstimateTagsLimitRule(86400, new ArrayList<>(List.of("legacy", "primary"))),
                        new PendingForecastEstimateExposureRangeRule(6.7, 3712.1),
                        new PendingForecastEstimateAllowedReviewerRule(
                                new ArrayList<>(List.of("scheduled", "primary", "legacy"))),
                        new PendingForecastEstimateNameLengthRule(120))));
    }
}
