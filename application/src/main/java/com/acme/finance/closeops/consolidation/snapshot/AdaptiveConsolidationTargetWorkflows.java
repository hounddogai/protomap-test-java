package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveConsolidationTargetWorkflows {
    private AdaptiveConsolidationTargetWorkflows() {}

    public static AdaptiveConsolidationTargetService newAdaptiveConsolidationTargetService(AdaptiveConsolidationTargetStore store, Clock clock) {
        return new AdaptiveConsolidationTargetService(
                store,
                AdaptiveConsolidationTargetRules.defaultAdaptiveConsolidationTargetValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveConsolidationTargetEngines.defaultAdaptiveConsolidationTargetEngine());
    }
}
