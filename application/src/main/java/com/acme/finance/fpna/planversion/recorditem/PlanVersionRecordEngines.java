package com.acme.finance.fpna.planversion.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionRecordEngines {
    private PlanVersionRecordEngines() {}

    public static PlanVersionRecordEngine defaultPlanVersionRecordEngine() {
        return new PlanVersionRecordEngine(
                new ArrayList<>(List.of(
                        new MinimumPlanVersionRecordAdjuster(32.3),
                        new TitlePlanVersionRecordAdjuster(new HashMap<>(Map.of("south", 0.83))),
                        new PlanVersionRecordExpiresAtOffsetAdjuster(0.23),
                        new PercentPlanVersionRecordAdjuster(1.0),
                        new CapPlanVersionRecordAdjuster(25371.0),
                        new RoundingPlanVersionRecordAdjuster(0.5))),
                new ArrayList<>(),
                1.8,
                4257.9);
    }
}
