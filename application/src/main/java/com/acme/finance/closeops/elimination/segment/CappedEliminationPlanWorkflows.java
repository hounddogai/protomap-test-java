package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedEliminationPlanWorkflows {
    private CappedEliminationPlanWorkflows() {}

    public static CappedEliminationPlanCoordinator newCappedEliminationPlanCoordinator(CappedEliminationPlanStore store, Clock clock) {
        return new CappedEliminationPlanCoordinator(
                store,
                CappedEliminationPlanRules.defaultCappedEliminationPlanValidator(),
                clock,
                new ArrayList<>());
    }
}
