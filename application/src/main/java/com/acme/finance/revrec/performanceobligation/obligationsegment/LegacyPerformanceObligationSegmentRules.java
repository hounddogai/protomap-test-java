package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPerformanceObligationSegmentRules {
    private LegacyPerformanceObligationSegmentRules() {}

    public static LegacyPerformanceObligationSegmentValidator defaultLegacyPerformanceObligationSegmentValidator() {
        return new LegacyPerformanceObligationSegmentValidator(
                new ArrayList<>(List.of(
                        new LegacyPerformanceObligationSegmentContactEmailLengthRule(16),
                        new LegacyPerformanceObligationSegmentOwnerIdLengthRule(80),
                        new LegacyPerformanceObligationSegmentRequiredTitleRule(
                                "legacy performance obligation segment needs a value"),
                        new LegacyPerformanceObligationSegmentMinimumRangeRule(8.4, 4081.7))));
    }
}
