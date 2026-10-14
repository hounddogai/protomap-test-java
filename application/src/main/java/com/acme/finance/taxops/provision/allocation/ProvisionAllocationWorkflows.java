package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionAllocationWorkflows {
    private ProvisionAllocationWorkflows() {}

    public static ProvisionAllocationDesk newProvisionAllocationDesk(ProvisionAllocationStore store, Clock clock) {
        return new ProvisionAllocationDesk(
                store,
                ProvisionAllocationRules.defaultProvisionAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
