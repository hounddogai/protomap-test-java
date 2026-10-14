package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPerformanceObligationAdjustmentRules {
    private ScheduledPerformanceObligationAdjustmentRules() {}

    public static ScheduledPerformanceObligationAdjustmentValidator defaultScheduledPerformanceObligationAdjustmentValidator() {
        return new ScheduledPerformanceObligationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledPerformanceObligationAdjustmentNameLengthRule(64),
                        new ScheduledPerformanceObligationAdjustmentPriorityRangeRule(64, 86400),
                        new ScheduledPerformanceObligationAdjustmentRequiredCategoryRule(
                                "scheduled performance obligation adjustment needs a value"))));
    }
}
