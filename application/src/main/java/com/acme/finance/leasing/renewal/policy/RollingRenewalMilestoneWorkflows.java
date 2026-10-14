package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingRenewalMilestoneWorkflows {
    private RollingRenewalMilestoneWorkflows() {}

    public static RollingRenewalMilestoneCoordinator newRollingRenewalMilestoneCoordinator(RollingRenewalMilestoneStore store, Clock clock, Registry flags) {
        return new RollingRenewalMilestoneCoordinator(
                store,
                RollingRenewalMilestoneRules.defaultRollingRenewalMilestoneValidator(),
                clock,
                new ArrayList<>(),
                RollingRenewalMilestoneEngines.defaultRollingRenewalMilestoneEngine(flags));
    }
}
