package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedPeriodCloseAllocationWorkflows {
    private WeightedPeriodCloseAllocationWorkflows() {}

    public static WeightedPeriodCloseAllocationCoordinator newWeightedPeriodCloseAllocationCoordinator(WeightedPeriodCloseAllocationStore store, Clock clock, Registry flags) {
        return new WeightedPeriodCloseAllocationCoordinator(
                store,
                WeightedPeriodCloseAllocationRules.defaultWeightedPeriodCloseAllocationValidator(),
                clock,
                new ArrayList<>(),
                WeightedPeriodCloseAllocationEngines.defaultWeightedPeriodCloseAllocationEngine(flags));
    }
}
