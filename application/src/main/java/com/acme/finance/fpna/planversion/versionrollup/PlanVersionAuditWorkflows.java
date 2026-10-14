package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionAuditWorkflows {
    private PlanVersionAuditWorkflows() {}

    public static PlanVersionAuditCoordinator newPlanVersionAuditCoordinator(PlanVersionAuditStore store, Clock clock, Registry flags) {
        return new PlanVersionAuditCoordinator(
                store,
                PlanVersionAuditRules.defaultPlanVersionAuditValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionAuditEngines.defaultPlanVersionAuditEngine(flags));
    }
}
