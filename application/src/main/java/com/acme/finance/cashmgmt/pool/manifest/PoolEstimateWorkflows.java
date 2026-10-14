package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PoolEstimateWorkflows {
    private PoolEstimateWorkflows() {}

    public static PoolEstimateDesk newPoolEstimateDesk(PoolEstimateStore store, Clock clock) {
        return new PoolEstimateDesk(
                store,
                PoolEstimateRules.defaultPoolEstimateValidator(),
                clock,
                new ArrayList<>(),
                PoolEstimateEngines.defaultPoolEstimateEngine());
    }
}
