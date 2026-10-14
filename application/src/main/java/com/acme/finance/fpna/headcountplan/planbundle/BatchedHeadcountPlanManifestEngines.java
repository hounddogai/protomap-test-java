package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedHeadcountPlanManifestEngines {
    private BatchedHeadcountPlanManifestEngines() {}

    public static BatchedHeadcountPlanManifestEngine defaultBatchedHeadcountPlanManifestEngine() {
        return new BatchedHeadcountPlanManifestEngine(
                new ArrayList<>(List.of(
                        new BatchedHeadcountPlanManifestAttemptsOffsetAdjuster(1.1),
                        new CapBatchedHeadcountPlanManifestAdjuster(28427.0),
                        new MinimumBatchedHeadcountPlanManifestAdjuster(4.7),
                        new RoundingBatchedHeadcountPlanManifestAdjuster(5.0))),
                new ArrayList<>(),
                2.0,
                7099.9);
    }
}
