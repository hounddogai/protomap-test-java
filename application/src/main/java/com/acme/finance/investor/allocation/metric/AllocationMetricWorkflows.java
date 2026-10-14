package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationMetricWorkflows {
    private AllocationMetricWorkflows() {}

    public static AllocationMetricService newAllocationMetricService(AllocationMetricStore store, Clock clock, Registry flags) {
        return new AllocationMetricService(
                store,
                AllocationMetricRules.defaultAllocationMetricValidator(),
                clock,
                new ArrayList<>(),
                AllocationMetricEngines.defaultAllocationMetricEngine(flags));
    }
}
