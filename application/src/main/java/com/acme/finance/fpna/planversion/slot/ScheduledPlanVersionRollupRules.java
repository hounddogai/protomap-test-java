package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPlanVersionRollupRules {
    private ScheduledPlanVersionRollupRules() {}

    public static ScheduledPlanVersionRollupValidator defaultScheduledPlanVersionRollupValidator() {
        return new ScheduledPlanVersionRollupValidator(
                new ArrayList<>(List.of(
                        new ScheduledPlanVersionRollupRequiredLabelRule("scheduled plan version rollup needs this field"),
                        new ScheduledPlanVersionRollupCodePrefixRule("ACM"),
                        new ScheduledPlanVersionRollupBatchSizeRangeRule(32, 64))));
    }
}
