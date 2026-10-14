package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalAllocationMetricWorkflows {
    private RegionalAllocationMetricWorkflows() {}

    public static RegionalAllocationMetricDesk newRegionalAllocationMetricDesk(RegionalAllocationMetricStore store, Clock clock) {
        return new RegionalAllocationMetricDesk(
                store,
                RegionalAllocationMetricRules.defaultRegionalAllocationMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
