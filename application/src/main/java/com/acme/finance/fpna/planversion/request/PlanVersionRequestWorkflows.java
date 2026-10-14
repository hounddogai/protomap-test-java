package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionRequestWorkflows {
    private PlanVersionRequestWorkflows() {}

    public static PlanVersionRequestDesk newPlanVersionRequestDesk(PlanVersionRequestStore store, Clock clock) {
        return new PlanVersionRequestDesk(
                store,
                PlanVersionRequestRules.defaultPlanVersionRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
