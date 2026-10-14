package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReconciliationMilestoneWorkflows {
    private ReconciliationMilestoneWorkflows() {}

    public static ReconciliationMilestoneWorkflow newReconciliationMilestoneWorkflow(ReconciliationMilestoneStore store, Clock clock, Registry flags) {
        return new ReconciliationMilestoneWorkflow(
                store,
                ReconciliationMilestoneRules.defaultReconciliationMilestoneValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationMilestoneEngines.defaultReconciliationMilestoneEngine(flags));
    }
}
