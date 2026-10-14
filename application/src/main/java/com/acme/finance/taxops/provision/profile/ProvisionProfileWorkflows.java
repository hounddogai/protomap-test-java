package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionProfileWorkflows {
    private ProvisionProfileWorkflows() {}

    public static ProvisionProfileService newProvisionProfileService(ProvisionProfileStore store, Clock clock) {
        return new ProvisionProfileService(
                store,
                ProvisionProfileRules.defaultProvisionProfileValidator(),
                clock,
                new ArrayList<>(),
                ProvisionProfileEngines.defaultProvisionProfileEngine());
    }
}
