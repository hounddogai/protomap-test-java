package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPlanVersionSlotRules {
    private BatchedPlanVersionSlotRules() {}

    public static BatchedPlanVersionSlotValidator defaultBatchedPlanVersionSlotValidator() {
        return new BatchedPlanVersionSlotValidator(
                new ArrayList<>(List.of(
                        new BatchedPlanVersionSlotAllowedCodeRule(new ArrayList<>(List.of("default"))),
                        new BatchedPlanVersionSlotRequiredNameRule("batched plan version slot needs an entry"),
                        new BatchedPlanVersionSlotRequiredCodeRule("batched plan version slot needs an entry"),
                        new BatchedPlanVersionSlotInterestRateRangeRule(6.1, 2127.5),
                        new BatchedPlanVersionSlotNameLengthRule(3600))));
    }
}
