package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionBaselineWorkflows {
    private ProvisionBaselineWorkflows() {}

    public static ProvisionBaselineDesk newProvisionBaselineDesk(ProvisionBaselineStore store, Clock clock) {
        return new ProvisionBaselineDesk(
                store,
                ProvisionBaselineRules.defaultProvisionBaselineValidator(),
                clock,
                new ArrayList<>(),
                ProvisionBaselineEngines.defaultProvisionBaselineEngine());
    }
}
