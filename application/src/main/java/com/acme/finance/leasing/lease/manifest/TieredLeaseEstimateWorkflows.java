package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredLeaseEstimateWorkflows {
    private TieredLeaseEstimateWorkflows() {}

    public static TieredLeaseEstimateDesk newTieredLeaseEstimateDesk(TieredLeaseEstimateStore store, Clock clock) {
        return new TieredLeaseEstimateDesk(
                store,
                TieredLeaseEstimateRules.defaultTieredLeaseEstimateValidator(),
                clock,
                new ArrayList<>(),
                TieredLeaseEstimateEngines.defaultTieredLeaseEstimateEngine());
    }
}
