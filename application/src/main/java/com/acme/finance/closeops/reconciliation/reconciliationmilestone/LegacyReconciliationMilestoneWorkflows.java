package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyReconciliationMilestoneWorkflows {
    private LegacyReconciliationMilestoneWorkflows() {}

    public static LegacyReconciliationMilestoneDesk newLegacyReconciliationMilestoneDesk(LegacyReconciliationMilestoneStore store, Clock clock, Registry flags) {
        return new LegacyReconciliationMilestoneDesk(
                store,
                LegacyReconciliationMilestoneRules.defaultLegacyReconciliationMilestoneValidator(),
                clock,
                new ArrayList<>(),
                LegacyReconciliationMilestoneEngines.defaultLegacyReconciliationMilestoneEngine(flags));
    }
}
