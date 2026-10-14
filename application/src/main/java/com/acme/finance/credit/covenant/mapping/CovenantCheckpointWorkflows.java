package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantCheckpointWorkflows {
    private CovenantCheckpointWorkflows() {}

    public static CovenantCheckpointCoordinator newCovenantCheckpointCoordinator(CovenantCheckpointStore store, Clock clock, Registry flags) {
        return new CovenantCheckpointCoordinator(
                store,
                CovenantCheckpointRules.defaultCovenantCheckpointValidator(),
                clock,
                new ArrayList<>(),
                CovenantCheckpointEngines.defaultCovenantCheckpointEngine(flags));
    }
}
