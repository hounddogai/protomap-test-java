package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredRenewalGroupWorkflows {
    private TieredRenewalGroupWorkflows() {}

    public static TieredRenewalGroupCoordinator newTieredRenewalGroupCoordinator(TieredRenewalGroupStore store, Clock clock) {
        return new TieredRenewalGroupCoordinator(
                store,
                TieredRenewalGroupRules.defaultTieredRenewalGroupValidator(),
                clock,
                new ArrayList<>(),
                TieredRenewalGroupEngines.defaultTieredRenewalGroupEngine());
    }
}
