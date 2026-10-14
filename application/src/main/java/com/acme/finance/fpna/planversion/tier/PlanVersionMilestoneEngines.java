package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionMilestoneEngines {
    private PlanVersionMilestoneEngines() {}

    public static PlanVersionMilestoneEngine defaultPlanVersionMilestoneEngine() {
        return new PlanVersionMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingPlanVersionMilestoneAdjuster(5.0),
                        new TitlePlanVersionMilestoneAdjuster(new HashMap<>(Map.of("online", 0.78, "central", 1.29))),
                        new MinimumPlanVersionMilestoneAdjuster(3.7),
                        new PlanVersionMilestoneDiscountOffsetAdjuster(1.37),
                        new PercentPlanVersionMilestoneAdjuster(-7.0))),
                new ArrayList<>(),
                3.8,
                72492.4);
    }
}
