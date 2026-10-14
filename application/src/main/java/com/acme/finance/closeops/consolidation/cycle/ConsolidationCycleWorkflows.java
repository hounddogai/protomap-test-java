package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ConsolidationCycleWorkflows {
    private ConsolidationCycleWorkflows() {}

    public static ConsolidationCycleService newConsolidationCycleService(ConsolidationCycleStore store, Clock clock, Registry flags) {
        return new ConsolidationCycleService(
                store,
                ConsolidationCycleRules.defaultConsolidationCycleValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationCycleEngines.defaultConsolidationCycleEngine(flags));
    }
}
