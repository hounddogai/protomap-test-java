package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationProposalWorkflows {
    private EliminationProposalWorkflows() {}

    public static EliminationProposalDesk newEliminationProposalDesk(EliminationProposalStore store, Clock clock) {
        return new EliminationProposalDesk(
                store,
                EliminationProposalRules.defaultEliminationProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
