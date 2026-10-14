package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantManifestWorkflows {
    private CovenantManifestWorkflows() {}

    public static CovenantManifestManager newCovenantManifestManager(CovenantManifestStore store, Clock clock) {
        return new CovenantManifestManager(
                store,
                CovenantManifestRules.defaultCovenantManifestValidator(),
                clock,
                new ArrayList<>(),
                CovenantManifestEngines.defaultCovenantManifestEngine());
    }
}
