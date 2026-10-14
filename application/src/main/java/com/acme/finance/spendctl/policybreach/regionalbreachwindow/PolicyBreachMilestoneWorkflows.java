package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PolicyBreachMilestoneWorkflows {
    private PolicyBreachMilestoneWorkflows() {}

    public static PolicyBreachMilestoneDesk newPolicyBreachMilestoneDesk(PolicyBreachMilestoneStore store, Clock clock, Registry flags) {
        return new PolicyBreachMilestoneDesk(
                store,
                PolicyBreachMilestoneRules.defaultPolicyBreachMilestoneValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachMilestoneEngines.defaultPolicyBreachMilestoneEngine(flags));
    }
}
