package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationMappingWorkflows {
    private ConsolidationMappingWorkflows() {}

    public static ConsolidationMappingWorkflow newConsolidationMappingWorkflow(ConsolidationMappingStore store, Clock clock) {
        return new ConsolidationMappingWorkflow(
                store,
                ConsolidationMappingRules.defaultConsolidationMappingValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationMappingEngines.defaultConsolidationMappingEngine());
    }
}
