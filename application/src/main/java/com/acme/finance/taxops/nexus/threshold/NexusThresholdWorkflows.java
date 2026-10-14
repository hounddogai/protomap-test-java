package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusThresholdWorkflows {
    private NexusThresholdWorkflows() {}

    public static NexusThresholdCoordinator newNexusThresholdCoordinator(NexusThresholdStore store, Clock clock) {
        return new NexusThresholdCoordinator(
                store,
                NexusThresholdRules.defaultNexusThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
