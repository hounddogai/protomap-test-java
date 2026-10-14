package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceBundleWorkflows {
    private StandalonePriceBundleWorkflows() {}

    public static StandalonePriceBundleCoordinator newStandalonePriceBundleCoordinator(StandalonePriceBundleStore store, Clock clock) {
        return new StandalonePriceBundleCoordinator(
                store,
                StandalonePriceBundleRules.defaultStandalonePriceBundleValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceBundleEngines.defaultStandalonePriceBundleEngine());
    }
}
