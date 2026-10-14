package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledFilingRuleWorkflows {
    private ScheduledFilingRuleWorkflows() {}

    public static ScheduledFilingRuleManager newScheduledFilingRuleManager(ScheduledFilingRuleStore store, Clock clock, Registry flags) {
        return new ScheduledFilingRuleManager(
                store,
                ScheduledFilingRuleRules.defaultScheduledFilingRuleValidator(),
                clock,
                new ArrayList<>(),
                ScheduledFilingRuleEngines.defaultScheduledFilingRuleEngine(flags));
    }
}
