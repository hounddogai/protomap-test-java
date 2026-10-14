package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackConsolidationRollupWorkflows {
    private FallbackConsolidationRollupWorkflows() {}

    public static FallbackConsolidationRollupCoordinator newFallbackConsolidationRollupCoordinator(FallbackConsolidationRollupStore store, Clock clock) {
        return new FallbackConsolidationRollupCoordinator(
                store,
                FallbackConsolidationRollupRules.defaultFallbackConsolidationRollupValidator(),
                clock,
                new ArrayList<>(),
                FallbackConsolidationRollupEngines.defaultFallbackConsolidationRollupEngine());
    }
}
