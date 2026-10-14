package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackNexusScheduleWorkflows {
    private FallbackNexusScheduleWorkflows() {}

    public static FallbackNexusScheduleCoordinator newFallbackNexusScheduleCoordinator(FallbackNexusScheduleStore store, Clock clock, Registry flags) {
        return new FallbackNexusScheduleCoordinator(
                store,
                FallbackNexusScheduleRules.defaultFallbackNexusScheduleValidator(),
                clock,
                new ArrayList<>(),
                FallbackNexusScheduleEngines.defaultFallbackNexusScheduleEngine(flags));
    }
}
