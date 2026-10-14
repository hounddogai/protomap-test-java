package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionOverrideWorkflows {
    private ProvisionOverrideWorkflows() {}

    public static ProvisionOverrideWorkflow newProvisionOverrideWorkflow(ProvisionOverrideStore store, Clock clock) {
        return new ProvisionOverrideWorkflow(
                store,
                ProvisionOverrideRules.defaultProvisionOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
