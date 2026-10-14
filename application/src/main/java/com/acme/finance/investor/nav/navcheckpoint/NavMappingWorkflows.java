package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NavMappingWorkflows {
    private NavMappingWorkflows() {}

    public static NavMappingWorkflow newNavMappingWorkflow(NavMappingStore store, Clock clock, Registry flags) {
        return new NavMappingWorkflow(
                store,
                NavMappingRules.defaultNavMappingValidator(),
                clock,
                new ArrayList<>(),
                NavMappingEngines.defaultNavMappingEngine(flags));
    }
}
