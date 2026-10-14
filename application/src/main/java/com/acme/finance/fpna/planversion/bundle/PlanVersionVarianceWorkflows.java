package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionVarianceWorkflows {
    private PlanVersionVarianceWorkflows() {}

    public static PlanVersionVarianceCoordinator newPlanVersionVarianceCoordinator(PlanVersionVarianceStore store, Clock clock) {
        return new PlanVersionVarianceCoordinator(
                store,
                PlanVersionVarianceRules.defaultPlanVersionVarianceValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionVarianceEngines.defaultPlanVersionVarianceEngine());
    }
}
