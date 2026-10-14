package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceOverrideWorkflows {
    private StandalonePriceOverrideWorkflows() {}

    public static StandalonePriceOverrideService newStandalonePriceOverrideService(StandalonePriceOverrideStore store, Clock clock) {
        return new StandalonePriceOverrideService(
                store,
                StandalonePriceOverrideRules.defaultStandalonePriceOverrideValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceOverrideEngines.defaultStandalonePriceOverrideEngine());
    }
}
