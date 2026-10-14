package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionGroupWorkflows {
    private ProvisionGroupWorkflows() {}

    public static ProvisionGroupService newProvisionGroupService(ProvisionGroupStore store, Clock clock) {
        return new ProvisionGroupService(
                store,
                ProvisionGroupRules.defaultProvisionGroupValidator(),
                clock,
                new ArrayList<>(),
                ProvisionGroupEngines.defaultProvisionGroupEngine());
    }
}
