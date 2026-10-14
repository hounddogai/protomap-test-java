package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyDistributionSnapshotWorkflows {
    private LegacyDistributionSnapshotWorkflows() {}

    public static LegacyDistributionSnapshotCoordinator newLegacyDistributionSnapshotCoordinator(LegacyDistributionSnapshotStore store, Clock clock) {
        return new LegacyDistributionSnapshotCoordinator(
                store,
                LegacyDistributionSnapshotRules.defaultLegacyDistributionSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
