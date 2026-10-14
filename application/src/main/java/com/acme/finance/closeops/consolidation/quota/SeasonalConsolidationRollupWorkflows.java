package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalConsolidationRollupWorkflows {
    private SeasonalConsolidationRollupWorkflows() {}

    public static SeasonalConsolidationRollupDesk newSeasonalConsolidationRollupDesk(SeasonalConsolidationRollupStore store, Clock clock) {
        return new SeasonalConsolidationRollupDesk(
                store,
                SeasonalConsolidationRollupRules.defaultSeasonalConsolidationRollupValidator(),
                clock,
                new ArrayList<>(),
                SeasonalConsolidationRollupEngines.defaultSeasonalConsolidationRollupEngine());
    }
}
