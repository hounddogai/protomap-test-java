package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StandalonePriceSlotWorkflows {
    private StandalonePriceSlotWorkflows() {}

    public static StandalonePriceSlotService newStandalonePriceSlotService(StandalonePriceSlotStore store, Clock clock, Registry flags) {
        return new StandalonePriceSlotService(
                store,
                StandalonePriceSlotRules.defaultStandalonePriceSlotValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceSlotEngines.defaultStandalonePriceSlotEngine(flags));
    }
}
