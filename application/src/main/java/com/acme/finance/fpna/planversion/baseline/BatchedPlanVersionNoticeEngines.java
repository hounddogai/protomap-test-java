package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPlanVersionNoticeEngines {
    private BatchedPlanVersionNoticeEngines() {}

    public static BatchedPlanVersionNoticeEngine defaultBatchedPlanVersionNoticeEngine(Registry flags) {
        return new BatchedPlanVersionNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedPlanVersionNoticeAdjuster(0.05),
                        new CapBatchedPlanVersionNoticeAdjuster(29815.0),
                        new FlaggedBatchedPlanVersionNoticeAdjuster(flags, "batched-plan-version-notice-capped", 7.0),
                        new MinimumBatchedPlanVersionNoticeAdjuster(1.2))),
                new ArrayList<>(),
                3.5,
                93817.1);
    }
}
