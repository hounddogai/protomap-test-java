package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionDigestWorkflows {
    private ProvisionDigestWorkflows() {}

    public static ProvisionDigestCoordinator newProvisionDigestCoordinator(ProvisionDigestStore store, Clock clock, Registry flags) {
        return new ProvisionDigestCoordinator(
                store,
                ProvisionDigestRules.defaultProvisionDigestValidator(),
                clock,
                new ArrayList<>(),
                ProvisionDigestEngines.defaultProvisionDigestEngine(flags));
    }
}
