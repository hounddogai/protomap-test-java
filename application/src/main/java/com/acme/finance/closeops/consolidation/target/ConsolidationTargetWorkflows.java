package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationTargetWorkflows {
    private ConsolidationTargetWorkflows() {}

    public static ConsolidationTargetCoordinator newConsolidationTargetCoordinator(ConsolidationTargetStore store, Clock clock) {
        return new ConsolidationTargetCoordinator(
                store,
                ConsolidationTargetRules.defaultConsolidationTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
