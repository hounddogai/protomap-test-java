package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationManifestWorkflows {
    private EliminationManifestWorkflows() {}

    public static EliminationManifestCoordinator newEliminationManifestCoordinator(EliminationManifestStore store, Clock clock) {
        return new EliminationManifestCoordinator(
                store,
                EliminationManifestRules.defaultEliminationManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
