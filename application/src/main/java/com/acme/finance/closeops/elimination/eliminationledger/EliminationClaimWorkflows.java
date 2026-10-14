package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationClaimWorkflows {
    private EliminationClaimWorkflows() {}

    public static EliminationClaimService newEliminationClaimService(EliminationClaimStore store, Clock clock) {
        return new EliminationClaimService(
                store,
                EliminationClaimRules.defaultEliminationClaimValidator(),
                clock,
                new ArrayList<>(),
                EliminationClaimEngines.defaultEliminationClaimEngine());
    }
}
