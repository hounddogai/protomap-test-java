package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionCheckpointWorkflows {
    private ProvisionCheckpointWorkflows() {}

    public static ProvisionCheckpointManager newProvisionCheckpointManager(ProvisionCheckpointStore store, Clock clock, Registry flags) {
        return new ProvisionCheckpointManager(
                store,
                ProvisionCheckpointRules.defaultProvisionCheckpointValidator(),
                clock,
                new ArrayList<>(),
                ProvisionCheckpointEngines.defaultProvisionCheckpointEngine(flags));
    }
}
