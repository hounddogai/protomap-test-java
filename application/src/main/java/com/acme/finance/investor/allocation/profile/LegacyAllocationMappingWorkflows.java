package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyAllocationMappingWorkflows {
    private LegacyAllocationMappingWorkflows() {}

    public static LegacyAllocationMappingCoordinator newLegacyAllocationMappingCoordinator(LegacyAllocationMappingStore store, Clock clock, Registry flags) {
        return new LegacyAllocationMappingCoordinator(
                store,
                LegacyAllocationMappingRules.defaultLegacyAllocationMappingValidator(),
                clock,
                new ArrayList<>(),
                LegacyAllocationMappingEngines.defaultLegacyAllocationMappingEngine(flags));
    }
}
