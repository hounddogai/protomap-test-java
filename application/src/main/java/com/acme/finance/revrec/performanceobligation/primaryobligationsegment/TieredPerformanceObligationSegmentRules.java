package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class TieredPerformanceObligationSegmentRules {
    private TieredPerformanceObligationSegmentRules() {}

    public static TieredPerformanceObligationSegmentValidator defaultTieredPerformanceObligationSegmentValidator() {
        return new TieredPerformanceObligationSegmentValidator(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationSegmentCeilingRangeRule(3.1, 3551.9),
                        new TieredPerformanceObligationSegmentDiscountRangeRule(8.5, 238.7),
                        new TieredPerformanceObligationSegmentRequiredSegmentRule(
                                "tiered performance obligation segment needs an entry"),
                        new TieredPerformanceObligationSegmentPrincipalRangeRule(2.5, 2240.0))));
    }
}
