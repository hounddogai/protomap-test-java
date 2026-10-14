package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationRollupWorkflows {
    private ConsolidationRollupWorkflows() {}

    public static ConsolidationRollupDesk newConsolidationRollupDesk(ConsolidationRollupStore store, Clock clock) {
        return new ConsolidationRollupDesk(
                store,
                ConsolidationRollupRules.defaultConsolidationRollupValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationRollupEngines.defaultConsolidationRollupEngine());
    }
}
