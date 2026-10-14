package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionAllocationWorkflows {
    private PlanVersionAllocationWorkflows() {}

    public static PlanVersionAllocationWorkflow newPlanVersionAllocationWorkflow(PlanVersionAllocationStore store, Clock clock, Registry flags) {
        return new PlanVersionAllocationWorkflow(
                store,
                PlanVersionAllocationRules.defaultPlanVersionAllocationValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionAllocationEngines.defaultPlanVersionAllocationEngine(flags));
    }
}
