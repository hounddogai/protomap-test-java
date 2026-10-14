package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionMappingWorkflows {
    private ProvisionMappingWorkflows() {}

    public static ProvisionMappingWorkflow newProvisionMappingWorkflow(ProvisionMappingStore store, Clock clock, Registry flags) {
        return new ProvisionMappingWorkflow(
                store,
                ProvisionMappingRules.defaultProvisionMappingValidator(),
                clock,
                new ArrayList<>(),
                ProvisionMappingEngines.defaultProvisionMappingEngine(flags));
    }
}
