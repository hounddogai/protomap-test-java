package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredLeaseRollupWorkflows {
    private TieredLeaseRollupWorkflows() {}

    public static TieredLeaseRollupDesk newTieredLeaseRollupDesk(TieredLeaseRollupStore store, Clock clock, Registry flags) {
        return new TieredLeaseRollupDesk(
                store,
                TieredLeaseRollupRules.defaultTieredLeaseRollupValidator(),
                clock,
                new ArrayList<>(),
                TieredLeaseRollupEngines.defaultTieredLeaseRollupEngine(flags));
    }
}
