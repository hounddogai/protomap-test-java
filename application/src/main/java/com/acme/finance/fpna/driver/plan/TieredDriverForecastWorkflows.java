package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredDriverForecastWorkflows {
    private TieredDriverForecastWorkflows() {}

    public static TieredDriverForecastCoordinator newTieredDriverForecastCoordinator(TieredDriverForecastStore store, Clock clock) {
        return new TieredDriverForecastCoordinator(
                store,
                TieredDriverForecastRules.defaultTieredDriverForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
