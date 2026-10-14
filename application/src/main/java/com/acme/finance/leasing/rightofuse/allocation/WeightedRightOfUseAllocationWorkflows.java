package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedRightOfUseAllocationWorkflows {
    private WeightedRightOfUseAllocationWorkflows() {}

    public static WeightedRightOfUseAllocationCoordinator newWeightedRightOfUseAllocationCoordinator(WeightedRightOfUseAllocationStore store, Clock clock) {
        return new WeightedRightOfUseAllocationCoordinator(
                store,
                WeightedRightOfUseAllocationRules.defaultWeightedRightOfUseAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
