package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanBudgetWorkflows {
    private HeadcountPlanBudgetWorkflows() {}

    public static HeadcountPlanBudgetService newHeadcountPlanBudgetService(HeadcountPlanBudgetStore store, Clock clock, Registry flags) {
        return new HeadcountPlanBudgetService(
                store,
                HeadcountPlanBudgetRules.defaultHeadcountPlanBudgetValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanBudgetEngines.defaultHeadcountPlanBudgetEngine(flags));
    }
}
