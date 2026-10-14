package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantBundleWorkflows {
    private CovenantBundleWorkflows() {}

    public static CovenantBundleManager newCovenantBundleManager(CovenantBundleStore store, Clock clock, Registry flags) {
        return new CovenantBundleManager(
                store,
                CovenantBundleRules.defaultCovenantBundleValidator(),
                clock,
                new ArrayList<>(),
                CovenantBundleEngines.defaultCovenantBundleEngine(flags));
    }
}
