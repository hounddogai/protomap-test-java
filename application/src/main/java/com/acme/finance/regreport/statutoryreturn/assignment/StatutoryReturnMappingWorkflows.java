package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnMappingWorkflows {
    private StatutoryReturnMappingWorkflows() {}

    public static StatutoryReturnMappingCoordinator newStatutoryReturnMappingCoordinator(StatutoryReturnMappingStore store, Clock clock) {
        return new StatutoryReturnMappingCoordinator(
                store,
                StatutoryReturnMappingRules.defaultStatutoryReturnMappingValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnMappingEngines.defaultStatutoryReturnMappingEngine());
    }
}
