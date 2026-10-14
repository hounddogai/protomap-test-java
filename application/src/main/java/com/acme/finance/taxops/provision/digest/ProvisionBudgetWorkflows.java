package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionBudgetWorkflows {
    private ProvisionBudgetWorkflows() {}

    public static ProvisionBudgetManager newProvisionBudgetManager(ProvisionBudgetStore store, Clock clock, Registry flags) {
        return new ProvisionBudgetManager(
                store,
                ProvisionBudgetRules.defaultProvisionBudgetValidator(),
                clock,
                new ArrayList<>(),
                ProvisionBudgetEngines.defaultProvisionBudgetEngine(flags));
    }
}
