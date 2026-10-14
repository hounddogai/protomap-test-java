package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public final class BatchedScenarioOverrideEngines {
    private BatchedScenarioOverrideEngines() {}

    public static BatchedScenarioOverrideEngine defaultBatchedScenarioOverrideEngine() {
        return new BatchedScenarioOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedScenarioOverrideAdjuster(45.5),
                        new RoundingBatchedScenarioOverrideAdjuster(5.0),
                        new TieredBatchedScenarioOverrideAdjuster(
                                new ArrayList<>(List.of(4752.0, 6184.0, 6735.0, 9536.0)),
                                new ArrayList<>(List.of(1.1, 0.9, 0.91, 1.09))),
                        new BatchedScenarioOverrideUpdatedAtOffsetAdjuster(1.78),
                        new CapBatchedScenarioOverrideAdjuster(15932.0))),
                new ArrayList<>(),
                0.1,
                63847.3);
    }
}
