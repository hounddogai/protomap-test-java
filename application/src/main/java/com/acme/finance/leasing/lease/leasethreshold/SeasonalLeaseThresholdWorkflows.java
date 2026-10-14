package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalLeaseThresholdWorkflows {
    private SeasonalLeaseThresholdWorkflows() {}

    public static SeasonalLeaseThresholdManager newSeasonalLeaseThresholdManager(SeasonalLeaseThresholdStore store, Clock clock) {
        return new SeasonalLeaseThresholdManager(
                store,
                SeasonalLeaseThresholdRules.defaultSeasonalLeaseThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
