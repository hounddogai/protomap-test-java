package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PendingHeadcountPlanOverrideEngines {
    private PendingHeadcountPlanOverrideEngines() {}

    public static PendingHeadcountPlanOverrideEngine defaultPendingHeadcountPlanOverrideEngine() {
        return new PendingHeadcountPlanOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingHeadcountPlanOverrideAdjuster(0.1),
                        new PercentPendingHeadcountPlanOverrideAdjuster(22.1),
                        new TieredPendingHeadcountPlanOverrideAdjuster(
                                new ArrayList<>(List.of(1774.0, 4843.0, 5021.0)),
                                new ArrayList<>(List.of(0.87, 1.08, 0.82))))),
                new ArrayList<>(),
                3.0,
                78730.3);
    }
}
