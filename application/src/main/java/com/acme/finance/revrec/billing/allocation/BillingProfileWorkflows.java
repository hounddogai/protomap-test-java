package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingProfileWorkflows {
    private BillingProfileWorkflows() {}

    public static BillingProfileWorkflow newBillingProfileWorkflow(BillingProfileStore store, Clock clock) {
        return new BillingProfileWorkflow(
                store,
                BillingProfileRules.defaultBillingProfileValidator(),
                clock,
                new ArrayList<>(),
                BillingProfileEngines.defaultBillingProfileEngine());
    }
}
