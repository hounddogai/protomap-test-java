package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseMappingWorkflows {
    private PeriodCloseMappingWorkflows() {}

    public static PeriodCloseMappingCoordinator newPeriodCloseMappingCoordinator(PeriodCloseMappingStore store, Clock clock, Registry flags) {
        return new PeriodCloseMappingCoordinator(
                store,
                PeriodCloseMappingRules.defaultPeriodCloseMappingValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseMappingEngines.defaultPeriodCloseMappingEngine(flags));
    }
}
