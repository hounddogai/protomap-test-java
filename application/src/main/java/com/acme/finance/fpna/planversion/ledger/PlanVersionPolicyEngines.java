package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionPolicyEngines {
    private PlanVersionPolicyEngines() {}

    public static PlanVersionPolicyEngine defaultPlanVersionPolicyEngine() {
        return new PlanVersionPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredPlanVersionPolicyAdjuster(
                                new ArrayList<>(List.of(283.0, 8918.0)),
                                new ArrayList<>(List.of(1.01, 1.18))),
                        new RoundingPlanVersionPolicyAdjuster(0.5),
                        new PercentPlanVersionPolicyAdjuster(-7.4),
                        new PlanVersionPolicyFloorValueOffsetAdjuster(0.71),
                        new NamePlanVersionPolicyAdjuster(new HashMap<>(Map.of("south", 1.28, "online", 1.22))))),
                new ArrayList<>(),
                4.4,
                93249.8);
    }
}
