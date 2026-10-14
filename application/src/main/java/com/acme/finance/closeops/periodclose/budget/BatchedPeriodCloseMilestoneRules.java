package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPeriodCloseMilestoneRules {
    private BatchedPeriodCloseMilestoneRules() {}

    public static BatchedPeriodCloseMilestoneValidator defaultBatchedPeriodCloseMilestoneValidator() {
        return new BatchedPeriodCloseMilestoneValidator(
                new ArrayList<>(List.of(
                        new BatchedPeriodCloseMilestoneDurationMinutesRangeRule(16, 80),
                        new BatchedPeriodCloseMilestoneInterestRateRangeRule(3.6, 702.8),
                        new BatchedPeriodCloseMilestoneRequiredTitleRule("batched period close milestone needs a value"),
                        new BatchedPeriodCloseMilestonePinnedGuardRule(16),
                        new BatchedPeriodCloseMilestoneAllowedCodeRule(new ArrayList<>()),
                        new BatchedPeriodCloseMilestoneCodePrefixRule("X"))));
    }
}
