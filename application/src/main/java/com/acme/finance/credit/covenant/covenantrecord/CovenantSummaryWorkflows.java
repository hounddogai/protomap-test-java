package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantSummaryWorkflows {
    private CovenantSummaryWorkflows() {}

    public static CovenantSummaryCoordinator newCovenantSummaryCoordinator(CovenantSummaryStore store, Clock clock, Registry flags) {
        return new CovenantSummaryCoordinator(
                store,
                CovenantSummaryRules.defaultCovenantSummaryValidator(),
                clock,
                new ArrayList<>(),
                CovenantSummaryEngines.defaultCovenantSummaryEngine(flags));
    }
}
