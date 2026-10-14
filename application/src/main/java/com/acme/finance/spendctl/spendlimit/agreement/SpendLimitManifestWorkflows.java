package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitManifestWorkflows {
    private SpendLimitManifestWorkflows() {}

    public static SpendLimitManifestCoordinator newSpendLimitManifestCoordinator(SpendLimitManifestStore store, Clock clock) {
        return new SpendLimitManifestCoordinator(
                store,
                SpendLimitManifestRules.defaultSpendLimitManifestValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitManifestEngines.defaultSpendLimitManifestEngine());
    }
}
