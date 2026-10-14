package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedCreditLinePlanEngines {
    private BatchedCreditLinePlanEngines() {}

    public static BatchedCreditLinePlanEngine defaultBatchedCreditLinePlanEngine(Registry flags) {
        return new BatchedCreditLinePlanEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedCreditLinePlanAdjuster(16.8),
                        new MinimumBatchedCreditLinePlanAdjuster(37.2),
                        new BatchedCreditLinePlanScoreOffsetAdjuster(1.89),
                        new FlaggedBatchedCreditLinePlanAdjuster(flags, "batched-credit-line-plan-regional", 1.6))),
                new ArrayList<>(),
                1.5,
                96454.6);
    }
}
