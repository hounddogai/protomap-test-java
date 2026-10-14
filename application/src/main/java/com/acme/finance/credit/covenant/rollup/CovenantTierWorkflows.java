package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantTierWorkflows {
    private CovenantTierWorkflows() {}

    public static CovenantTierWorkflow newCovenantTierWorkflow(CovenantTierStore store, Clock clock, Registry flags) {
        return new CovenantTierWorkflow(
                store,
                CovenantTierRules.defaultCovenantTierValidator(),
                clock,
                new ArrayList<>(),
                CovenantTierEngines.defaultCovenantTierEngine(flags));
    }
}
