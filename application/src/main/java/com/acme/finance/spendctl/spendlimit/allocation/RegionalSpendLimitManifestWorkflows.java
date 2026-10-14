package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalSpendLimitManifestWorkflows {
    private RegionalSpendLimitManifestWorkflows() {}

    public static RegionalSpendLimitManifestCoordinator newRegionalSpendLimitManifestCoordinator(RegionalSpendLimitManifestStore store, Clock clock) {
        return new RegionalSpendLimitManifestCoordinator(
                store,
                RegionalSpendLimitManifestRules.defaultRegionalSpendLimitManifestValidator(),
                clock,
                new ArrayList<>(),
                RegionalSpendLimitManifestEngines.defaultRegionalSpendLimitManifestEngine());
    }
}
