package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPerformanceObligationCycleRules {
    private BatchedPerformanceObligationCycleRules() {}

    public static BatchedPerformanceObligationCycleValidator defaultBatchedPerformanceObligationCycleValidator() {
        return new BatchedPerformanceObligationCycleValidator(
                new ArrayList<>(List.of(
                        new BatchedPerformanceObligationCycleAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new BatchedPerformanceObligationCycleNameLengthRule(16),
                        new BatchedPerformanceObligationCycleActiveGuardRule(6.8),
                        new BatchedPerformanceObligationCycleRequiredDescriptionRule(
                                "batched performance obligation cycle needs this field"),
                        new BatchedPerformanceObligationCycleCodeLengthRule(64))));
    }
}
