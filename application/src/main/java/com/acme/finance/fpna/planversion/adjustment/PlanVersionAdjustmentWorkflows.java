package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionAdjustmentWorkflows {
    private PlanVersionAdjustmentWorkflows() {}

    public static PlanVersionAdjustmentService newPlanVersionAdjustmentService(PlanVersionAdjustmentStore store, Clock clock) {
        return new PlanVersionAdjustmentService(
                store,
                PlanVersionAdjustmentRules.defaultPlanVersionAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
