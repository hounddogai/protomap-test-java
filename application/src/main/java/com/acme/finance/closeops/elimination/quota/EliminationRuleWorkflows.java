package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationRuleWorkflows {
    private EliminationRuleWorkflows() {}

    public static EliminationRuleWorkflow newEliminationRuleWorkflow(EliminationRuleStore store, Clock clock) {
        return new EliminationRuleWorkflow(
                store,
                EliminationRuleRules.defaultEliminationRuleValidator(),
                clock,
                new ArrayList<>(),
                EliminationRuleEngines.defaultEliminationRuleEngine());
    }
}
