package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BillingMilestoneWorkflows {
    private BillingMilestoneWorkflows() {}

    public static BillingMilestoneManager newBillingMilestoneManager(BillingMilestoneStore store, Clock clock, Registry flags) {
        return new BillingMilestoneManager(
                store,
                BillingMilestoneRules.defaultBillingMilestoneValidator(),
                clock,
                new ArrayList<>(),
                BillingMilestoneEngines.defaultBillingMilestoneEngine(flags));
    }
}
