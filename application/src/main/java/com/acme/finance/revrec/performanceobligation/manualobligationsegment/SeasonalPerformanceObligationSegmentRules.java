package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPerformanceObligationSegmentRules {
    private SeasonalPerformanceObligationSegmentRules() {}

    public static SeasonalPerformanceObligationSegmentValidator defaultSeasonalPerformanceObligationSegmentValidator() {
        return new SeasonalPerformanceObligationSegmentValidator(
                new ArrayList<>(List.of(
                        new SeasonalPerformanceObligationSegmentAllowedRegionRule(new ArrayList<>(List.of("global", "rolling"))),
                        new SeasonalPerformanceObligationSegmentMinimumRangeRule(3.6, 4124.4),
                        new SeasonalPerformanceObligationSegmentRequiredRegionRule(
                                "seasonal performance obligation segment needs a value"),
                        new SeasonalPerformanceObligationSegmentCodeLengthRule(32),
                        new SeasonalPerformanceObligationSegmentRegionLengthRule(86400))));
    }
}
