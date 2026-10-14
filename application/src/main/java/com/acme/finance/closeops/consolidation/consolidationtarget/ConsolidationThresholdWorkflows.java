package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ConsolidationThresholdWorkflows {
    private ConsolidationThresholdWorkflows() {}

    public static ConsolidationThresholdCoordinator newConsolidationThresholdCoordinator(ConsolidationThresholdStore store, Clock clock, Registry flags) {
        return new ConsolidationThresholdCoordinator(
                store,
                ConsolidationThresholdRules.defaultConsolidationThresholdValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationThresholdEngines.defaultConsolidationThresholdEngine(flags));
    }
}
