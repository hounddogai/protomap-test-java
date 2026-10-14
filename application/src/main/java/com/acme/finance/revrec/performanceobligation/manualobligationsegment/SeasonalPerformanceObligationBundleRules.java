package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPerformanceObligationBundleRules {
    private SeasonalPerformanceObligationBundleRules() {}

    public static SeasonalPerformanceObligationBundleValidator defaultSeasonalPerformanceObligationBundleValidator() {
        return new SeasonalPerformanceObligationBundleValidator(
                new ArrayList<>(List.of(
                        new SeasonalPerformanceObligationBundleRequiredTitleRule(
                                "seasonal performance obligation bundle needs an entry"),
                        new SeasonalPerformanceObligationBundleRequiredCodeRule(
                                "seasonal performance obligation bundle needs an entry"),
                        new SeasonalPerformanceObligationBundleCodePrefixRule("ACM"))));
    }
}
