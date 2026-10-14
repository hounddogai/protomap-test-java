package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallThresholdWorkflows {
    private CapitalCallThresholdWorkflows() {}

    public static CapitalCallThresholdManager newCapitalCallThresholdManager(CapitalCallThresholdStore store, Clock clock, Registry flags) {
        return new CapitalCallThresholdManager(
                store,
                CapitalCallThresholdRules.defaultCapitalCallThresholdValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallThresholdEngines.defaultCapitalCallThresholdEngine(flags));
    }
}
