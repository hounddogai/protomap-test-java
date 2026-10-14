package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PoolTierWorkflows {
    private PoolTierWorkflows() {}

    public static PoolTierWorkflow newPoolTierWorkflow(PoolTierStore store, Clock clock, Registry flags) {
        return new PoolTierWorkflow(
                store,
                PoolTierRules.defaultPoolTierValidator(),
                clock,
                new ArrayList<>(),
                PoolTierEngines.defaultPoolTierEngine(flags));
    }
}
