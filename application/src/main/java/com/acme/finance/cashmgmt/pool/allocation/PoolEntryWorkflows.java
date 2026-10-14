package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PoolEntryWorkflows {
    private PoolEntryWorkflows() {}

    public static PoolEntryCoordinator newPoolEntryCoordinator(PoolEntryStore store, Clock clock, Registry flags) {
        return new PoolEntryCoordinator(
                store,
                PoolEntryRules.defaultPoolEntryValidator(),
                clock,
                new ArrayList<>(),
                PoolEntryEngines.defaultPoolEntryEngine(flags));
    }
}
