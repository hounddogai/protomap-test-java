package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingLimitBreachMilestoneWorkflows {
    private RollingLimitBreachMilestoneWorkflows() {}

    public static RollingLimitBreachMilestoneDesk newRollingLimitBreachMilestoneDesk(RollingLimitBreachMilestoneStore store, Clock clock) {
        return new RollingLimitBreachMilestoneDesk(
                store,
                RollingLimitBreachMilestoneRules.defaultRollingLimitBreachMilestoneValidator(),
                clock,
                new ArrayList<>(),
                RollingLimitBreachMilestoneEngines.defaultRollingLimitBreachMilestoneEngine());
    }
}
