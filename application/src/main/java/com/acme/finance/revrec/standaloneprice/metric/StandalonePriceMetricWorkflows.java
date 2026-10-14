package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceMetricWorkflows {
    private StandalonePriceMetricWorkflows() {}

    public static StandalonePriceMetricCoordinator newStandalonePriceMetricCoordinator(StandalonePriceMetricStore store, Clock clock) {
        return new StandalonePriceMetricCoordinator(
                store,
                StandalonePriceMetricRules.defaultStandalonePriceMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
