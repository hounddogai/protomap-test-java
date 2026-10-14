package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledConsolidationQuotaWorkflows {
    private ScheduledConsolidationQuotaWorkflows() {}

    public static ScheduledConsolidationQuotaService newScheduledConsolidationQuotaService(ScheduledConsolidationQuotaStore store, Clock clock) {
        return new ScheduledConsolidationQuotaService(
                store,
                ScheduledConsolidationQuotaRules.defaultScheduledConsolidationQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
