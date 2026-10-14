package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveHeadcountPlanBatchEngines {
    private AdaptiveHeadcountPlanBatchEngines() {}

    public static AdaptiveHeadcountPlanBatchEngine defaultAdaptiveHeadcountPlanBatchEngine(Registry flags) {
        return new AdaptiveHeadcountPlanBatchEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveHeadcountPlanBatchAdjuster(16.4),
                        new FlaggedAdaptiveHeadcountPlanBatchAdjuster(flags, "adaptive-headcount-plan-batch-primary", -1.1),
                        new TieredAdaptiveHeadcountPlanBatchAdjuster(
                                new ArrayList<>(List.of(105.0, 1020.0)),
                                new ArrayList<>(List.of(1.0, 0.93))),
                        new MinimumAdaptiveHeadcountPlanBatchAdjuster(45.6),
                        new CapAdaptiveHeadcountPlanBatchAdjuster(7132.0),
                        new AdaptiveHeadcountPlanBatchSequenceOffsetAdjuster(0.82))),
                new ArrayList<>(),
                3.3,
                84176.5);
    }
}
