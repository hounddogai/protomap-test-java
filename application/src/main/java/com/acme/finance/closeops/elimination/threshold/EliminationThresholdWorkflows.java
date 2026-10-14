package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationThresholdWorkflows {
    private EliminationThresholdWorkflows() {}

    public static EliminationThresholdManager newEliminationThresholdManager(EliminationThresholdStore store, Clock clock) {
        return new EliminationThresholdManager(
                store,
                EliminationThresholdRules.defaultEliminationThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
