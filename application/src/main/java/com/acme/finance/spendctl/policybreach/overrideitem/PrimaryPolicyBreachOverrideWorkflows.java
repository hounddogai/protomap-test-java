package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryPolicyBreachOverrideWorkflows {
    private PrimaryPolicyBreachOverrideWorkflows() {}

    public static PrimaryPolicyBreachOverrideManager newPrimaryPolicyBreachOverrideManager(PrimaryPolicyBreachOverrideStore store, Clock clock) {
        return new PrimaryPolicyBreachOverrideManager(
                store,
                PrimaryPolicyBreachOverrideRules.defaultPrimaryPolicyBreachOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
