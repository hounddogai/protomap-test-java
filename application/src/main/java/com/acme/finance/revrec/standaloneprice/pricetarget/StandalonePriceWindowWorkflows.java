package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceWindowWorkflows {
    private StandalonePriceWindowWorkflows() {}

    public static StandalonePriceWindowCoordinator newStandalonePriceWindowCoordinator(StandalonePriceWindowStore store, Clock clock) {
        return new StandalonePriceWindowCoordinator(
                store,
                StandalonePriceWindowRules.defaultStandalonePriceWindowValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceWindowEngines.defaultStandalonePriceWindowEngine());
    }
}
