package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionWindowWorkflows {
    private ProvisionWindowWorkflows() {}

    public static ProvisionWindowService newProvisionWindowService(ProvisionWindowStore store, Clock clock) {
        return new ProvisionWindowService(
                store,
                ProvisionWindowRules.defaultProvisionWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
