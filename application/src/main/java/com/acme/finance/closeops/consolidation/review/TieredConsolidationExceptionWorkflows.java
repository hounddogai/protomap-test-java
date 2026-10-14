package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredConsolidationExceptionWorkflows {
    private TieredConsolidationExceptionWorkflows() {}

    public static TieredConsolidationExceptionWorkflow newTieredConsolidationExceptionWorkflow(TieredConsolidationExceptionStore store, Clock clock) {
        return new TieredConsolidationExceptionWorkflow(
                store,
                TieredConsolidationExceptionRules.defaultTieredConsolidationExceptionValidator(),
                clock,
                new ArrayList<>(),
                TieredConsolidationExceptionEngines.defaultTieredConsolidationExceptionEngine());
    }
}
