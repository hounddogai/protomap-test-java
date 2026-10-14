package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantClaimWorkflows {
    private CovenantClaimWorkflows() {}

    public static CovenantClaimManager newCovenantClaimManager(CovenantClaimStore store, Clock clock, Registry flags) {
        return new CovenantClaimManager(
                store,
                CovenantClaimRules.defaultCovenantClaimValidator(),
                clock,
                new ArrayList<>(),
                CovenantClaimEngines.defaultCovenantClaimEngine(flags));
    }
}
