package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationQuotaWorkflows {
    private ConsolidationQuotaWorkflows() {}

    public static ConsolidationQuotaWorkflow newConsolidationQuotaWorkflow(ConsolidationQuotaStore store, Clock clock) {
        return new ConsolidationQuotaWorkflow(
                store,
                ConsolidationQuotaRules.defaultConsolidationQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
