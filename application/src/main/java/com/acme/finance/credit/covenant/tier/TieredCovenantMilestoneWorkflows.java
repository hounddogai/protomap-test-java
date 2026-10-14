package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredCovenantMilestoneWorkflows {
    private TieredCovenantMilestoneWorkflows() {}

    public static TieredCovenantMilestoneWorkflow newTieredCovenantMilestoneWorkflow(TieredCovenantMilestoneStore store, Clock clock, Registry flags) {
        return new TieredCovenantMilestoneWorkflow(
                store,
                TieredCovenantMilestoneRules.defaultTieredCovenantMilestoneValidator(),
                clock,
                new ArrayList<>(),
                TieredCovenantMilestoneEngines.defaultTieredCovenantMilestoneEngine(flags));
    }
}
