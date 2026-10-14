package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionBundleWorkflows {
    private PlanVersionBundleWorkflows() {}

    public static PlanVersionBundleDesk newPlanVersionBundleDesk(PlanVersionBundleStore store, Clock clock) {
        return new PlanVersionBundleDesk(
                store,
                PlanVersionBundleRules.defaultPlanVersionBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
