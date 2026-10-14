package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingEliminationExceptionWorkflows {
    private PendingEliminationExceptionWorkflows() {}

    public static PendingEliminationExceptionDesk newPendingEliminationExceptionDesk(PendingEliminationExceptionStore store, Clock clock) {
        return new PendingEliminationExceptionDesk(
                store,
                PendingEliminationExceptionRules.defaultPendingEliminationExceptionValidator(),
                clock,
                new ArrayList<>(),
                PendingEliminationExceptionEngines.defaultPendingEliminationExceptionEngine());
    }
}
