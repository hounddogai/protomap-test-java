package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackEliminationBatchWorkflows {
    private FallbackEliminationBatchWorkflows() {}

    public static FallbackEliminationBatchDesk newFallbackEliminationBatchDesk(FallbackEliminationBatchStore store, Clock clock) {
        return new FallbackEliminationBatchDesk(
                store,
                FallbackEliminationBatchRules.defaultFallbackEliminationBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
