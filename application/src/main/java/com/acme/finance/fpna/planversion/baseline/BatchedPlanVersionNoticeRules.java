package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPlanVersionNoticeRules {
    private BatchedPlanVersionNoticeRules() {}

    public static BatchedPlanVersionNoticeValidator defaultBatchedPlanVersionNoticeValidator() {
        return new BatchedPlanVersionNoticeValidator(
                new ArrayList<>(List.of(
                        new BatchedPlanVersionNoticeAllowedNameRule(new ArrayList<>(List.of("weighted"))),
                        new BatchedPlanVersionNoticeWindowDaysRangeRule(64, 255),
                        new BatchedPlanVersionNoticeRequiredCodeRule("batched plan version notice needs an entry"))));
    }
}
