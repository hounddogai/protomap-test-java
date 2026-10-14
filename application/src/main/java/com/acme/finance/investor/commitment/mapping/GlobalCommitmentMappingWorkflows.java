package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCommitmentMappingWorkflows {
    private GlobalCommitmentMappingWorkflows() {}

    public static GlobalCommitmentMappingManager newGlobalCommitmentMappingManager(GlobalCommitmentMappingStore store, Clock clock) {
        return new GlobalCommitmentMappingManager(
                store,
                GlobalCommitmentMappingRules.defaultGlobalCommitmentMappingValidator(),
                clock,
                new ArrayList<>(),
                GlobalCommitmentMappingEngines.defaultGlobalCommitmentMappingEngine());
    }
}
