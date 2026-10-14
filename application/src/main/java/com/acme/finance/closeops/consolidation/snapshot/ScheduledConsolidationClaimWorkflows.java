package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledConsolidationClaimWorkflows {
    private ScheduledConsolidationClaimWorkflows() {}

    public static ScheduledConsolidationClaimCoordinator newScheduledConsolidationClaimCoordinator(ScheduledConsolidationClaimStore store, Clock clock, Registry flags) {
        return new ScheduledConsolidationClaimCoordinator(
                store,
                ScheduledConsolidationClaimRules.defaultScheduledConsolidationClaimValidator(),
                clock,
                new ArrayList<>(),
                ScheduledConsolidationClaimEngines.defaultScheduledConsolidationClaimEngine(flags));
    }
}
