package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingSweepAllocationWorkflows {
    private RollingSweepAllocationWorkflows() {}

    public static RollingSweepAllocationManager newRollingSweepAllocationManager(RollingSweepAllocationStore store, Clock clock) {
        return new RollingSweepAllocationManager(
                store,
                RollingSweepAllocationRules.defaultRollingSweepAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
