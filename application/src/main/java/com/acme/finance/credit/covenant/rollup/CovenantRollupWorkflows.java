package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantRollupWorkflows {
    private CovenantRollupWorkflows() {}

    public static CovenantRollupDesk newCovenantRollupDesk(CovenantRollupStore store, Clock clock, Registry flags) {
        return new CovenantRollupDesk(
                store,
                CovenantRollupRules.defaultCovenantRollupValidator(),
                clock,
                new ArrayList<>(),
                CovenantRollupEngines.defaultCovenantRollupEngine(flags));
    }
}
