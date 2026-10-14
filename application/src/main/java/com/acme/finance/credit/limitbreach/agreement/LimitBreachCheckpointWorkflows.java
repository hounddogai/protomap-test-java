package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LimitBreachCheckpointWorkflows {
    private LimitBreachCheckpointWorkflows() {}

    public static LimitBreachCheckpointCoordinator newLimitBreachCheckpointCoordinator(LimitBreachCheckpointStore store, Clock clock, Registry flags) {
        return new LimitBreachCheckpointCoordinator(
                store,
                LimitBreachCheckpointRules.defaultLimitBreachCheckpointValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachCheckpointEngines.defaultLimitBreachCheckpointEngine(flags));
    }
}
