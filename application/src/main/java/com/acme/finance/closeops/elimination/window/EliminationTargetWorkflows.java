package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationTargetWorkflows {
    private EliminationTargetWorkflows() {}

    public static EliminationTargetWorkflow newEliminationTargetWorkflow(EliminationTargetStore store, Clock clock) {
        return new EliminationTargetWorkflow(
                store,
                EliminationTargetRules.defaultEliminationTargetValidator(),
                clock,
                new ArrayList<>(),
                EliminationTargetEngines.defaultEliminationTargetEngine());
    }
}
