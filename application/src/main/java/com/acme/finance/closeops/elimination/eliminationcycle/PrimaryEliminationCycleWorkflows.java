package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryEliminationCycleWorkflows {
    private PrimaryEliminationCycleWorkflows() {}

    public static PrimaryEliminationCycleDesk newPrimaryEliminationCycleDesk(PrimaryEliminationCycleStore store, Clock clock) {
        return new PrimaryEliminationCycleDesk(
                store,
                PrimaryEliminationCycleRules.defaultPrimaryEliminationCycleValidator(),
                clock,
                new ArrayList<>(),
                PrimaryEliminationCycleEngines.defaultPrimaryEliminationCycleEngine());
    }
}
