package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyEliminationRollupWorkflows {
    private LegacyEliminationRollupWorkflows() {}

    public static LegacyEliminationRollupDesk newLegacyEliminationRollupDesk(LegacyEliminationRollupStore store, Clock clock) {
        return new LegacyEliminationRollupDesk(
                store,
                LegacyEliminationRollupRules.defaultLegacyEliminationRollupValidator(),
                clock,
                new ArrayList<>(),
                LegacyEliminationRollupEngines.defaultLegacyEliminationRollupEngine());
    }
}
