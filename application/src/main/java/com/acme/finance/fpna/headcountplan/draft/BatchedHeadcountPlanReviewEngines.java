package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedHeadcountPlanReviewEngines {
    private BatchedHeadcountPlanReviewEngines() {}

    public static BatchedHeadcountPlanReviewEngine defaultBatchedHeadcountPlanReviewEngine(Registry flags) {
        return new BatchedHeadcountPlanReviewEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedHeadcountPlanReviewAdjuster(
                                new ArrayList<>(List.of(4730.0, 7867.0, 8565.0, 9938.0)),
                                new ArrayList<>(List.of(0.87, 0.88, 0.99, 0.94))),
                        new FlaggedBatchedHeadcountPlanReviewAdjuster(flags, "batched-headcount-plan-review-default", -0.6),
                        new TitleBatchedHeadcountPlanReviewAdjuster(new HashMap<>(Map.of("online", 1.08))),
                        new BatchedHeadcountPlanReviewFloorValueOffsetAdjuster(1.91))),
                new ArrayList<>(),
                1.9,
                47916.9);
    }
}
