package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveEliminationCheckpointWorkflows {
    private AdaptiveEliminationCheckpointWorkflows() {}

    public static AdaptiveEliminationCheckpointCoordinator newAdaptiveEliminationCheckpointCoordinator(AdaptiveEliminationCheckpointStore store, Clock clock) {
        return new AdaptiveEliminationCheckpointCoordinator(
                store,
                AdaptiveEliminationCheckpointRules.defaultAdaptiveEliminationCheckpointValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveEliminationCheckpointEngines.defaultAdaptiveEliminationCheckpointEngine());
    }
}
