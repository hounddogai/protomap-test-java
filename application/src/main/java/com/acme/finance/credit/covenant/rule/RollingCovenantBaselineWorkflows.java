package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingCovenantBaselineWorkflows {
    private RollingCovenantBaselineWorkflows() {}

    public static RollingCovenantBaselineManager newRollingCovenantBaselineManager(RollingCovenantBaselineStore store, Clock clock, Registry flags) {
        return new RollingCovenantBaselineManager(
                store,
                RollingCovenantBaselineRules.defaultRollingCovenantBaselineValidator(),
                clock,
                new ArrayList<>(),
                RollingCovenantBaselineEngines.defaultRollingCovenantBaselineEngine(flags));
    }
}
