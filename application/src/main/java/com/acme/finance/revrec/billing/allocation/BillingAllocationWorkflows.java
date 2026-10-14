package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingAllocationWorkflows {
    private BillingAllocationWorkflows() {}

    public static BillingAllocationCoordinator newBillingAllocationCoordinator(BillingAllocationStore store, Clock clock) {
        return new BillingAllocationCoordinator(
                store,
                BillingAllocationRules.defaultBillingAllocationValidator(),
                clock,
                new ArrayList<>(),
                BillingAllocationEngines.defaultBillingAllocationEngine());
    }
}
