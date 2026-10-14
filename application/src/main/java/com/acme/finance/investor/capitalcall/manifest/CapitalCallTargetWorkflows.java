package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallTargetWorkflows {
    private CapitalCallTargetWorkflows() {}

    public static CapitalCallTargetManager newCapitalCallTargetManager(CapitalCallTargetStore store, Clock clock, Registry flags) {
        return new CapitalCallTargetManager(
                store,
                CapitalCallTargetRules.defaultCapitalCallTargetValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallTargetEngines.defaultCapitalCallTargetEngine(flags));
    }
}
