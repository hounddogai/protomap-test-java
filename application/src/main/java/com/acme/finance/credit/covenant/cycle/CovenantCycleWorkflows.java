package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantCycleWorkflows {
    private CovenantCycleWorkflows() {}

    public static CovenantCycleWorkflow newCovenantCycleWorkflow(CovenantCycleStore store, Clock clock) {
        return new CovenantCycleWorkflow(
                store,
                CovenantCycleRules.defaultCovenantCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
