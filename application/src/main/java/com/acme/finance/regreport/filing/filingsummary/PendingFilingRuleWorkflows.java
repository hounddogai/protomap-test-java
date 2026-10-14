package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingFilingRuleWorkflows {
    private PendingFilingRuleWorkflows() {}

    public static PendingFilingRuleCoordinator newPendingFilingRuleCoordinator(PendingFilingRuleStore store, Clock clock, Registry flags) {
        return new PendingFilingRuleCoordinator(
                store,
                PendingFilingRuleRules.defaultPendingFilingRuleValidator(),
                clock,
                new ArrayList<>(),
                PendingFilingRuleEngines.defaultPendingFilingRuleEngine(flags));
    }
}
