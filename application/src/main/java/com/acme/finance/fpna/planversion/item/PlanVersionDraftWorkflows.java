package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionDraftWorkflows {
    private PlanVersionDraftWorkflows() {}

    public static PlanVersionDraftManager newPlanVersionDraftManager(PlanVersionDraftStore store, Clock clock) {
        return new PlanVersionDraftManager(
                store,
                PlanVersionDraftRules.defaultPlanVersionDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
