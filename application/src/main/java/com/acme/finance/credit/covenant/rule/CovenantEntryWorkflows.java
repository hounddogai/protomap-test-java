package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantEntryWorkflows {
    private CovenantEntryWorkflows() {}

    public static CovenantEntryManager newCovenantEntryManager(CovenantEntryStore store, Clock clock) {
        return new CovenantEntryManager(
                store,
                CovenantEntryRules.defaultCovenantEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
