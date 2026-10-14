package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredDriverOverrideWorkflows {
    private TieredDriverOverrideWorkflows() {}

    public static TieredDriverOverrideCoordinator newTieredDriverOverrideCoordinator(TieredDriverOverrideStore store, Clock clock) {
        return new TieredDriverOverrideCoordinator(
                store,
                TieredDriverOverrideRules.defaultTieredDriverOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
