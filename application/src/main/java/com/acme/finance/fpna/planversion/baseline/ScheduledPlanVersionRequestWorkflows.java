package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledPlanVersionRequestWorkflows {
    private ScheduledPlanVersionRequestWorkflows() {}

    public static ScheduledPlanVersionRequestWorkflow newScheduledPlanVersionRequestWorkflow(ScheduledPlanVersionRequestStore store, Clock clock, Registry flags) {
        return new ScheduledPlanVersionRequestWorkflow(
                store,
                ScheduledPlanVersionRequestRules.defaultScheduledPlanVersionRequestValidator(),
                clock,
                new ArrayList<>(),
                ScheduledPlanVersionRequestEngines.defaultScheduledPlanVersionRequestEngine(flags));
    }
}
