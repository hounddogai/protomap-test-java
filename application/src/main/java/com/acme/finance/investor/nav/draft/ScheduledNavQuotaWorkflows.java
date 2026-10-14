package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledNavQuotaWorkflows {
    private ScheduledNavQuotaWorkflows() {}

    public static ScheduledNavQuotaWorkflow newScheduledNavQuotaWorkflow(ScheduledNavQuotaStore store, Clock clock, Registry flags) {
        return new ScheduledNavQuotaWorkflow(
                store,
                ScheduledNavQuotaRules.defaultScheduledNavQuotaValidator(),
                clock,
                new ArrayList<>(),
                ScheduledNavQuotaEngines.defaultScheduledNavQuotaEngine(flags));
    }
}
