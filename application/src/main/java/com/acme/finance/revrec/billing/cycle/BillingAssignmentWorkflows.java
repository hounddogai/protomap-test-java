package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingAssignmentWorkflows {
    private BillingAssignmentWorkflows() {}

    public static BillingAssignmentWorkflow newBillingAssignmentWorkflow(BillingAssignmentStore store, Clock clock) {
        return new BillingAssignmentWorkflow(
                store,
                BillingAssignmentRules.defaultBillingAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
