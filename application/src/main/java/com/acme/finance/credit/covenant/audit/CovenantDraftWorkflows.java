package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantDraftWorkflows {
    private CovenantDraftWorkflows() {}

    public static CovenantDraftCoordinator newCovenantDraftCoordinator(CovenantDraftStore store, Clock clock) {
        return new CovenantDraftCoordinator(
                store,
                CovenantDraftRules.defaultCovenantDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
