package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantPlanWorkflows {
    private CovenantPlanWorkflows() {}

    public static CovenantPlanService newCovenantPlanService(CovenantPlanStore store, Clock clock, Registry flags) {
        return new CovenantPlanService(
                store,
                CovenantPlanRules.defaultCovenantPlanValidator(),
                clock,
                new ArrayList<>(),
                CovenantPlanEngines.defaultCovenantPlanEngine(flags));
    }
}
