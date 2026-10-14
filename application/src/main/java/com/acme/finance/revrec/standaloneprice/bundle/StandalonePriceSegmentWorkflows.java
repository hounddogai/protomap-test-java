package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceSegmentWorkflows {
    private StandalonePriceSegmentWorkflows() {}

    public static StandalonePriceSegmentCoordinator newStandalonePriceSegmentCoordinator(StandalonePriceSegmentStore store, Clock clock) {
        return new StandalonePriceSegmentCoordinator(
                store,
                StandalonePriceSegmentRules.defaultStandalonePriceSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
