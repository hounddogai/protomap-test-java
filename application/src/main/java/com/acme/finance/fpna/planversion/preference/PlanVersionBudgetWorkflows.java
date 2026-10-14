package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionBudgetWorkflows {
    private PlanVersionBudgetWorkflows() {}

    public static PlanVersionBudgetService newPlanVersionBudgetService(PlanVersionBudgetStore store, Clock clock, Registry flags) {
        return new PlanVersionBudgetService(
                store,
                PlanVersionBudgetRules.defaultPlanVersionBudgetValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionBudgetEngines.defaultPlanVersionBudgetEngine(flags));
    }
}
