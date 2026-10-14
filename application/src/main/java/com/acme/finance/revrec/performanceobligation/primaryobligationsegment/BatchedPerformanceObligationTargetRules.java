package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPerformanceObligationTargetRules {
    private BatchedPerformanceObligationTargetRules() {}

    public static BatchedPerformanceObligationTargetValidator defaultBatchedPerformanceObligationTargetValidator() {
        return new BatchedPerformanceObligationTargetValidator(
                new ArrayList<>(List.of(
                        new BatchedPerformanceObligationTargetAllowedLabelRule(
                                new ArrayList<>(List.of("legacy", "fallback", "default"))),
                        new BatchedPerformanceObligationTargetTaxRateRangeRule(1.2, 3142.7),
                        new BatchedPerformanceObligationTargetRequiredCostCenterRule(
                                "batched performance obligation target needs a value"),
                        new BatchedPerformanceObligationTargetRequiredLabelRule(
                                "batched performance obligation target needs a value"),
                        new BatchedPerformanceObligationTargetCodePrefixRule("OPS"),
                        new BatchedPerformanceObligationTargetWindowDaysRangeRule(16, 64))));
    }
}
