package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationPlanWorkflows {
    private EliminationPlanWorkflows() {}

    public static EliminationPlanService newEliminationPlanService(EliminationPlanStore store, Clock clock) {
        return new EliminationPlanService(
                store,
                EliminationPlanRules.defaultEliminationPlanValidator(),
                clock,
                new ArrayList<>());
    }
}
