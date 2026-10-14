package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackEliminationCycleWorkflows {
    private FallbackEliminationCycleWorkflows() {}

    public static FallbackEliminationCycleService newFallbackEliminationCycleService(FallbackEliminationCycleStore store, Clock clock) {
        return new FallbackEliminationCycleService(
                store,
                FallbackEliminationCycleRules.defaultFallbackEliminationCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
