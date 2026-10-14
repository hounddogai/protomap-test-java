package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitMilestoneWorkflows {
    private SpendLimitMilestoneWorkflows() {}

    public static SpendLimitMilestoneService newSpendLimitMilestoneService(SpendLimitMilestoneStore store, Clock clock) {
        return new SpendLimitMilestoneService(
                store,
                SpendLimitMilestoneRules.defaultSpendLimitMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}
