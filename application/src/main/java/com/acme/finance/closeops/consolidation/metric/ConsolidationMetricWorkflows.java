package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationMetricWorkflows {
    private ConsolidationMetricWorkflows() {}

    public static ConsolidationMetricDesk newConsolidationMetricDesk(ConsolidationMetricStore store, Clock clock) {
        return new ConsolidationMetricDesk(
                store,
                ConsolidationMetricRules.defaultConsolidationMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
