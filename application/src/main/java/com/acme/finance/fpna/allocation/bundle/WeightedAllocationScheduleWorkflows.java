package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedAllocationScheduleWorkflows {
    private WeightedAllocationScheduleWorkflows() {}

    public static WeightedAllocationScheduleWorkflow newWeightedAllocationScheduleWorkflow(WeightedAllocationScheduleStore store, Clock clock, Registry flags) {
        return new WeightedAllocationScheduleWorkflow(
                store,
                WeightedAllocationScheduleRules.defaultWeightedAllocationScheduleValidator(),
                clock,
                new ArrayList<>(),
                WeightedAllocationScheduleEngines.defaultWeightedAllocationScheduleEngine(flags));
    }
}
