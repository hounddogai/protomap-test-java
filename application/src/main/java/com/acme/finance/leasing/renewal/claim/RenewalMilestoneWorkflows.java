package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RenewalMilestoneWorkflows {
    private RenewalMilestoneWorkflows() {}

    public static RenewalMilestoneCoordinator newRenewalMilestoneCoordinator(RenewalMilestoneStore store, Clock clock, Registry flags) {
        return new RenewalMilestoneCoordinator(
                store,
                RenewalMilestoneRules.defaultRenewalMilestoneValidator(),
                clock,
                new ArrayList<>(),
                RenewalMilestoneEngines.defaultRenewalMilestoneEngine(flags));
    }
}
