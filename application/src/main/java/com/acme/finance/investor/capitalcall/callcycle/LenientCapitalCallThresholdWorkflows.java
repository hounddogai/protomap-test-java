package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientCapitalCallThresholdWorkflows {
    private LenientCapitalCallThresholdWorkflows() {}

    public static LenientCapitalCallThresholdCoordinator newLenientCapitalCallThresholdCoordinator(LenientCapitalCallThresholdStore store, Clock clock) {
        return new LenientCapitalCallThresholdCoordinator(
                store,
                LenientCapitalCallThresholdRules.defaultLenientCapitalCallThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
