package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantTargetWorkflows {
    private CovenantTargetWorkflows() {}

    public static CovenantTargetManager newCovenantTargetManager(CovenantTargetStore store, Clock clock) {
        return new CovenantTargetManager(
                store,
                CovenantTargetRules.defaultCovenantTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
