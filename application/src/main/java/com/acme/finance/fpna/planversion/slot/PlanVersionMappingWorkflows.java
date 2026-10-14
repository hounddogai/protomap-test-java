package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionMappingWorkflows {
    private PlanVersionMappingWorkflows() {}

    public static PlanVersionMappingWorkflow newPlanVersionMappingWorkflow(PlanVersionMappingStore store, Clock clock, Registry flags) {
        return new PlanVersionMappingWorkflow(
                store,
                PlanVersionMappingRules.defaultPlanVersionMappingValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionMappingEngines.defaultPlanVersionMappingEngine(flags));
    }
}
