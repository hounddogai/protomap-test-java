package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictEliminationExceptionWorkflows {
    private StrictEliminationExceptionWorkflows() {}

    public static StrictEliminationExceptionDesk newStrictEliminationExceptionDesk(StrictEliminationExceptionStore store, Clock clock, Registry flags) {
        return new StrictEliminationExceptionDesk(
                store,
                StrictEliminationExceptionRules.defaultStrictEliminationExceptionValidator(),
                clock,
                new ArrayList<>(),
                StrictEliminationExceptionEngines.defaultStrictEliminationExceptionEngine(flags));
    }
}
