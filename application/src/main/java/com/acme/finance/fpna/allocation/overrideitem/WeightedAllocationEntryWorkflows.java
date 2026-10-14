package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedAllocationEntryWorkflows {
    private WeightedAllocationEntryWorkflows() {}

    public static WeightedAllocationEntryDesk newWeightedAllocationEntryDesk(WeightedAllocationEntryStore store, Clock clock, Registry flags) {
        return new WeightedAllocationEntryDesk(
                store,
                WeightedAllocationEntryRules.defaultWeightedAllocationEntryValidator(),
                clock,
                new ArrayList<>(),
                WeightedAllocationEntryEngines.defaultWeightedAllocationEntryEngine(flags));
    }
}
