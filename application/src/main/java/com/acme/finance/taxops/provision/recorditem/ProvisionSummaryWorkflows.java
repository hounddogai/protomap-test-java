package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionSummaryWorkflows {
    private ProvisionSummaryWorkflows() {}

    public static ProvisionSummaryDesk newProvisionSummaryDesk(ProvisionSummaryStore store, Clock clock) {
        return new ProvisionSummaryDesk(
                store,
                ProvisionSummaryRules.defaultProvisionSummaryValidator(),
                clock,
                new ArrayList<>(),
                ProvisionSummaryEngines.defaultProvisionSummaryEngine());
    }
}
