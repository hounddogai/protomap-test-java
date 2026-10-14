package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceSlotEngines {
    private StandalonePriceSlotEngines() {}

    public static StandalonePriceSlotEngine defaultStandalonePriceSlotEngine(Registry flags) {
        return new StandalonePriceSlotEngine(
                new ArrayList<>(List.of(
                        new MinimumStandalonePriceSlotAdjuster(11.7),
                        new FlaggedStandalonePriceSlotAdjuster(flags, "standalone-price-slot-manual", -5.1),
                        new PercentStandalonePriceSlotAdjuster(7.0),
                        new CategoryStandalonePriceSlotAdjuster(new HashMap<>(Map.of("north", 0.78))))),
                new ArrayList<>(),
                1.9,
                28213.6);
    }
}
