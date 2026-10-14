package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BillingMappingWorkflows {
    private BillingMappingWorkflows() {}

    public static BillingMappingService newBillingMappingService(BillingMappingStore store, Clock clock, Registry flags) {
        return new BillingMappingService(
                store,
                BillingMappingRules.defaultBillingMappingValidator(),
                clock,
                new ArrayList<>(),
                BillingMappingEngines.defaultBillingMappingEngine(flags));
    }
}
