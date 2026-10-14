package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyPolicyBreachCycleWorkflows {
    private LegacyPolicyBreachCycleWorkflows() {}

    public static LegacyPolicyBreachCycleService newLegacyPolicyBreachCycleService(LegacyPolicyBreachCycleStore store, Clock clock) {
        return new LegacyPolicyBreachCycleService(
                store,
                LegacyPolicyBreachCycleRules.defaultLegacyPolicyBreachCycleValidator(),
                clock,
                new ArrayList<>(),
                LegacyPolicyBreachCycleEngines.defaultLegacyPolicyBreachCycleEngine());
    }
}
