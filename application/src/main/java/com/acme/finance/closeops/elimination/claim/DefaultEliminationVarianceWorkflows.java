package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultEliminationVarianceWorkflows {
    private DefaultEliminationVarianceWorkflows() {}

    public static DefaultEliminationVarianceService newDefaultEliminationVarianceService(DefaultEliminationVarianceStore store, Clock clock) {
        return new DefaultEliminationVarianceService(
                store,
                DefaultEliminationVarianceRules.defaultDefaultEliminationVarianceValidator(),
                clock,
                new ArrayList<>(),
                DefaultEliminationVarianceEngines.defaultDefaultEliminationVarianceEngine());
    }
}
