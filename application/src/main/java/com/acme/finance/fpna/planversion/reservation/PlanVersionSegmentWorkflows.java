package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionSegmentWorkflows {
    private PlanVersionSegmentWorkflows() {}

    public static PlanVersionSegmentWorkflow newPlanVersionSegmentWorkflow(PlanVersionSegmentStore store, Clock clock) {
        return new PlanVersionSegmentWorkflow(
                store,
                PlanVersionSegmentRules.defaultPlanVersionSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
