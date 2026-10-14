package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class EliminationTierWorkflows {
    private EliminationTierWorkflows() {}

    public static EliminationTierManager newEliminationTierManager(EliminationTierStore store, Clock clock, Registry flags) {
        return new EliminationTierManager(
                store,
                EliminationTierRules.defaultEliminationTierValidator(),
                clock,
                new ArrayList<>(),
                EliminationTierEngines.defaultEliminationTierEngine(flags));
    }
}
