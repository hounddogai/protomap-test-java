package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingThresholdWorkflows {
    private BillingThresholdWorkflows() {}

    public static BillingThresholdDesk newBillingThresholdDesk(BillingThresholdStore store, Clock clock) {
        return new BillingThresholdDesk(
                store,
                BillingThresholdRules.defaultBillingThresholdValidator(),
                clock,
                new ArrayList<>(),
                BillingThresholdEngines.defaultBillingThresholdEngine());
    }
}
