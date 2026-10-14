package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionRollupWorkflows {
    private PlanVersionRollupWorkflows() {}

    public static PlanVersionRollupDesk newPlanVersionRollupDesk(PlanVersionRollupStore store, Clock clock, Registry flags) {
        return new PlanVersionRollupDesk(
                store,
                PlanVersionRollupRules.defaultPlanVersionRollupValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionRollupEngines.defaultPlanVersionRollupEngine(flags));
    }
}
