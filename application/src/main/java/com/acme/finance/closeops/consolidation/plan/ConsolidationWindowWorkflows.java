package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationWindowWorkflows {
    private ConsolidationWindowWorkflows() {}

    public static ConsolidationWindowService newConsolidationWindowService(ConsolidationWindowStore store, Clock clock) {
        return new ConsolidationWindowService(
                store,
                ConsolidationWindowRules.defaultConsolidationWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
