package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DistributionMappingWorkflows {
    private DistributionMappingWorkflows() {}

    public static DistributionMappingManager newDistributionMappingManager(DistributionMappingStore store, Clock clock, Registry flags) {
        return new DistributionMappingManager(
                store,
                DistributionMappingRules.defaultDistributionMappingValidator(),
                clock,
                new ArrayList<>(),
                DistributionMappingEngines.defaultDistributionMappingEngine(flags));
    }
}
