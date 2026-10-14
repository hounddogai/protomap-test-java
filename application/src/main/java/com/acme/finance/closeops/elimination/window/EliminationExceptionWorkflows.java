package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationExceptionWorkflows {
    private EliminationExceptionWorkflows() {}

    public static EliminationExceptionCoordinator newEliminationExceptionCoordinator(EliminationExceptionStore store, Clock clock) {
        return new EliminationExceptionCoordinator(
                store,
                EliminationExceptionRules.defaultEliminationExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
