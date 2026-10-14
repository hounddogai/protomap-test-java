package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictPerformanceObligationPlanWorkflows {
    private StrictPerformanceObligationPlanWorkflows() {}

    public static StrictPerformanceObligationPlanWorkflow newStrictPerformanceObligationPlanWorkflow(StrictPerformanceObligationPlanStore store, Clock clock, Registry flags) {
        return new StrictPerformanceObligationPlanWorkflow(
                store,
                StrictPerformanceObligationPlanRules.defaultStrictPerformanceObligationPlanValidator(),
                clock,
                new ArrayList<>(),
                StrictPerformanceObligationPlanEngines.defaultStrictPerformanceObligationPlanEngine(flags));
    }
}
