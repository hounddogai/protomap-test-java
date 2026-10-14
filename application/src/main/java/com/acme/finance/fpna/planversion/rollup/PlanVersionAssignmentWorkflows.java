package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionAssignmentWorkflows {
    private PlanVersionAssignmentWorkflows() {}

    public static PlanVersionAssignmentWorkflow newPlanVersionAssignmentWorkflow(PlanVersionAssignmentStore store, Clock clock, Registry flags) {
        return new PlanVersionAssignmentWorkflow(
                store,
                PlanVersionAssignmentRules.defaultPlanVersionAssignmentValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionAssignmentEngines.defaultPlanVersionAssignmentEngine(flags));
    }
}
