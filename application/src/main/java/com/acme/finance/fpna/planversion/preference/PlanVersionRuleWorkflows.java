package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PlanVersionRuleWorkflows {
    private PlanVersionRuleWorkflows() {}

    public static PlanVersionRuleDesk newPlanVersionRuleDesk(PlanVersionRuleStore store, Clock clock, Registry flags) {
        return new PlanVersionRuleDesk(
                store,
                PlanVersionRuleRules.defaultPlanVersionRuleValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionRuleEngines.defaultPlanVersionRuleEngine(flags));
    }
}
