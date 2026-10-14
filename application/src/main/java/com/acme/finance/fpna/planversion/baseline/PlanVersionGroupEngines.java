package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionGroupEngines {
    private PlanVersionGroupEngines() {}

    public static PlanVersionGroupEngine defaultPlanVersionGroupEngine() {
        return new PlanVersionGroupEngine(
                new ArrayList<>(List.of(
                        new LabelPlanVersionGroupAdjuster(new HashMap<>(Map.of("central", 1.21, "east", 0.83, "west", 1.1))),
                        new RoundingPlanVersionGroupAdjuster(0.05),
                        new PlanVersionGroupInterestRateOffsetAdjuster(0.43))),
                new ArrayList<>(),
                3.3,
                39072.6);
    }
}
