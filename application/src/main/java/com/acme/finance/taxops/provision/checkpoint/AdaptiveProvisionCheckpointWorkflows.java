package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveProvisionCheckpointWorkflows {
    private AdaptiveProvisionCheckpointWorkflows() {}

    public static AdaptiveProvisionCheckpointManager newAdaptiveProvisionCheckpointManager(AdaptiveProvisionCheckpointStore store, Clock clock, Registry flags) {
        return new AdaptiveProvisionCheckpointManager(
                store,
                AdaptiveProvisionCheckpointRules.defaultAdaptiveProvisionCheckpointValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveProvisionCheckpointEngines.defaultAdaptiveProvisionCheckpointEngine(flags));
    }
}
