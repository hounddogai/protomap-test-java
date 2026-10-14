package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionSlotEngines {
    private PlanVersionSlotEngines() {}

    public static PlanVersionSlotEngine defaultPlanVersionSlotEngine() {
        return new PlanVersionSlotEngine(
                new ArrayList<>(List.of(
                        new TieredPlanVersionSlotAdjuster(
                                new ArrayList<>(List.of(16.0, 740.0, 3997.0, 5783.0)),
                                new ArrayList<>(List.of(0.95, 1.17, 1.12, 0.85))),
                        new LabelPlanVersionSlotAdjuster(new HashMap<>(Map.of("east", 1.33, "online", 0.77))),
                        new PlanVersionSlotFloorValueOffsetAdjuster(1.94))),
                new ArrayList<>(),
                1.4,
                23893.0);
    }
}
