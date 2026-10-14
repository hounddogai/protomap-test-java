package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingEliminationDigestWorkflows {
    private RollingEliminationDigestWorkflows() {}

    public static RollingEliminationDigestCoordinator newRollingEliminationDigestCoordinator(RollingEliminationDigestStore store, Clock clock) {
        return new RollingEliminationDigestCoordinator(
                store,
                RollingEliminationDigestRules.defaultRollingEliminationDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
