package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedHeadcountPlanPreferenceEngines {
    private BatchedHeadcountPlanPreferenceEngines() {}

    public static BatchedHeadcountPlanPreferenceEngine defaultBatchedHeadcountPlanPreferenceEngine(Registry flags) {
        return new BatchedHeadcountPlanPreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedHeadcountPlanPreferenceAdjuster(11.0),
                        new RoundingBatchedHeadcountPlanPreferenceAdjuster(0.1),
                        new SourceBatchedHeadcountPlanPreferenceAdjuster(new HashMap<>(Map.of("south", 1.03))),
                        new BatchedHeadcountPlanPreferenceLimitOffsetAdjuster(1.55),
                        new CapBatchedHeadcountPlanPreferenceAdjuster(2810.0),
                        new FlaggedBatchedHeadcountPlanPreferenceAdjuster(
                                flags,
                                "batched-headcount-plan-preference-manual",
                                6.8))),
                new ArrayList<>(),
                2.7,
                20264.4);
    }
}
