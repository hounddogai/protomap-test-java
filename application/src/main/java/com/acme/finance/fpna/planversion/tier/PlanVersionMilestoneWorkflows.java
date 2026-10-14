package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionMilestoneWorkflows {
    private PlanVersionMilestoneWorkflows() {}

    public static PlanVersionMilestoneManager newPlanVersionMilestoneManager(PlanVersionMilestoneStore store, Clock clock) {
        return new PlanVersionMilestoneManager(
                store,
                PlanVersionMilestoneRules.defaultPlanVersionMilestoneValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionMilestoneEngines.defaultPlanVersionMilestoneEngine());
    }
}
