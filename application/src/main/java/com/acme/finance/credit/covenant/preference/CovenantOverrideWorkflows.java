package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantOverrideWorkflows {
    private CovenantOverrideWorkflows() {}

    public static CovenantOverrideWorkflow newCovenantOverrideWorkflow(CovenantOverrideStore store, Clock clock) {
        return new CovenantOverrideWorkflow(
                store,
                CovenantOverrideRules.defaultCovenantOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
