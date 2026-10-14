package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledBillingThresholdWorkflows {
    private ScheduledBillingThresholdWorkflows() {}

    public static ScheduledBillingThresholdCoordinator newScheduledBillingThresholdCoordinator(ScheduledBillingThresholdStore store, Clock clock) {
        return new ScheduledBillingThresholdCoordinator(
                store,
                ScheduledBillingThresholdRules.defaultScheduledBillingThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
