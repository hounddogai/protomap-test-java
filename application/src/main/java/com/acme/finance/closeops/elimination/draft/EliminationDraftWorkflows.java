package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class EliminationDraftWorkflows {
    private EliminationDraftWorkflows() {}

    public static EliminationDraftService newEliminationDraftService(EliminationDraftStore store, Clock clock, Registry flags) {
        return new EliminationDraftService(
                store,
                EliminationDraftRules.defaultEliminationDraftValidator(),
                clock,
                new ArrayList<>(),
                EliminationDraftEngines.defaultEliminationDraftEngine(flags));
    }
}
