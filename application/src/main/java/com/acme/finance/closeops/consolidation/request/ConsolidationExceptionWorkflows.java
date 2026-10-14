package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationExceptionWorkflows {
    private ConsolidationExceptionWorkflows() {}

    public static ConsolidationExceptionDesk newConsolidationExceptionDesk(ConsolidationExceptionStore store, Clock clock) {
        return new ConsolidationExceptionDesk(
                store,
                ConsolidationExceptionRules.defaultConsolidationExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
