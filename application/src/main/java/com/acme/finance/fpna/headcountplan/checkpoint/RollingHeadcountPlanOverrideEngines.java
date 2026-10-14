package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingHeadcountPlanOverrideEngines {
    private RollingHeadcountPlanOverrideEngines() {}

    public static RollingHeadcountPlanOverrideEngine defaultRollingHeadcountPlanOverrideEngine() {
        return new RollingHeadcountPlanOverrideEngine(
                new ArrayList<>(List.of(
                        new TitleRollingHeadcountPlanOverrideAdjuster(
                                new HashMap<>(Map.of("retail", 1.33, "online", 0.94, "east", 1.36))),
                        new RollingHeadcountPlanOverrideFloorValueOffsetAdjuster(0.13),
                        new TieredRollingHeadcountPlanOverrideAdjuster(
                                new ArrayList<>(List.of(4314.0, 9532.0)),
                                new ArrayList<>(List.of(1.15, 0.99))))),
                new ArrayList<>(),
                2.3,
                15170.3);
    }
}
