package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingCovenantCycleWorkflows {
    private RollingCovenantCycleWorkflows() {}

    public static RollingCovenantCycleManager newRollingCovenantCycleManager(RollingCovenantCycleStore store, Clock clock) {
        return new RollingCovenantCycleManager(
                store,
                RollingCovenantCycleRules.defaultRollingCovenantCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
