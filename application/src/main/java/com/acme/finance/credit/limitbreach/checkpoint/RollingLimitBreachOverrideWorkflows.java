package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingLimitBreachOverrideWorkflows {
    private RollingLimitBreachOverrideWorkflows() {}

    public static RollingLimitBreachOverrideManager newRollingLimitBreachOverrideManager(RollingLimitBreachOverrideStore store, Clock clock) {
        return new RollingLimitBreachOverrideManager(
                store,
                RollingLimitBreachOverrideRules.defaultRollingLimitBreachOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
