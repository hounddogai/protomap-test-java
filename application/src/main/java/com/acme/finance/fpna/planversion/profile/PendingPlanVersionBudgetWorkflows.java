package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingPlanVersionBudgetWorkflows {
    private PendingPlanVersionBudgetWorkflows() {}

    public static PendingPlanVersionBudgetCoordinator newPendingPlanVersionBudgetCoordinator(PendingPlanVersionBudgetStore store, Clock clock, Registry flags) {
        return new PendingPlanVersionBudgetCoordinator(
                store,
                PendingPlanVersionBudgetRules.defaultPendingPlanVersionBudgetValidator(),
                clock,
                new ArrayList<>(),
                PendingPlanVersionBudgetEngines.defaultPendingPlanVersionBudgetEngine(flags));
    }
}
