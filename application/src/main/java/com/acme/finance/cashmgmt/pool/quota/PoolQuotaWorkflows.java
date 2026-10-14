package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PoolQuotaWorkflows {
    private PoolQuotaWorkflows() {}

    public static PoolQuotaWorkflow newPoolQuotaWorkflow(PoolQuotaStore store, Clock clock) {
        return new PoolQuotaWorkflow(
                store,
                PoolQuotaRules.defaultPoolQuotaValidator(),
                clock,
                new ArrayList<>(),
                PoolQuotaEngines.defaultPoolQuotaEngine());
    }
}
