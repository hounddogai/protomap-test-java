package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingNexusManifestWorkflows {
    private PendingNexusManifestWorkflows() {}

    public static PendingNexusManifestCoordinator newPendingNexusManifestCoordinator(PendingNexusManifestStore store, Clock clock) {
        return new PendingNexusManifestCoordinator(
                store,
                PendingNexusManifestRules.defaultPendingNexusManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
