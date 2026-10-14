package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionRuleWorkflows {
    private ProvisionRuleWorkflows() {}

    public static ProvisionRuleService newProvisionRuleService(ProvisionRuleStore store, Clock clock) {
        return new ProvisionRuleService(
                store,
                ProvisionRuleRules.defaultProvisionRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
