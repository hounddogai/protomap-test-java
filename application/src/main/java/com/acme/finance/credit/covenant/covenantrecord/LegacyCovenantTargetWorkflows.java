package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyCovenantTargetWorkflows {
    private LegacyCovenantTargetWorkflows() {}

    public static LegacyCovenantTargetWorkflow newLegacyCovenantTargetWorkflow(LegacyCovenantTargetStore store, Clock clock, Registry flags) {
        return new LegacyCovenantTargetWorkflow(
                store,
                LegacyCovenantTargetRules.defaultLegacyCovenantTargetValidator(),
                clock,
                new ArrayList<>(),
                LegacyCovenantTargetEngines.defaultLegacyCovenantTargetEngine(flags));
    }
}
