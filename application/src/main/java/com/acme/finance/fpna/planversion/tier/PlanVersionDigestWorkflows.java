package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionDigestWorkflows {
    private PlanVersionDigestWorkflows() {}

    public static PlanVersionDigestManager newPlanVersionDigestManager(PlanVersionDigestStore store, Clock clock, Registry flags) {
        return new PlanVersionDigestManager(
                store,
                PlanVersionDigestRules.defaultPlanVersionDigestValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionDigestEngines.defaultPlanVersionDigestEngine(flags));
    }
}
