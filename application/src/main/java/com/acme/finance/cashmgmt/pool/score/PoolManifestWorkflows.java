package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PoolManifestWorkflows {
    private PoolManifestWorkflows() {}

    public static PoolManifestDesk newPoolManifestDesk(PoolManifestStore store, Clock clock, Registry flags) {
        return new PoolManifestDesk(
                store,
                PoolManifestRules.defaultPoolManifestValidator(),
                clock,
                new ArrayList<>(),
                PoolManifestEngines.defaultPoolManifestEngine(flags));
    }
}
