package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingEliminationRollupWorkflows {
    private RollingEliminationRollupWorkflows() {}

    public static RollingEliminationRollupDesk newRollingEliminationRollupDesk(RollingEliminationRollupStore store, Clock clock) {
        return new RollingEliminationRollupDesk(
                store,
                RollingEliminationRollupRules.defaultRollingEliminationRollupValidator(),
                clock,
                new ArrayList<>(),
                RollingEliminationRollupEngines.defaultRollingEliminationRollupEngine());
    }
}
