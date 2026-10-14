package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalStandalonePriceSlotEngines {
    private GlobalStandalonePriceSlotEngines() {}

    public static GlobalStandalonePriceSlotEngine defaultGlobalStandalonePriceSlotEngine(Registry flags) {
        return new GlobalStandalonePriceSlotEngine(
                new ArrayList<>(List.of(
                        new NameGlobalStandalonePriceSlotAdjuster(new HashMap<>(Map.of("online", 1.4))),
                        new FlaggedGlobalStandalonePriceSlotAdjuster(flags, "global-standalone-price-slot-default", -6.4),
                        new PercentGlobalStandalonePriceSlotAdjuster(11.6),
                        new MinimumGlobalStandalonePriceSlotAdjuster(24.4),
                        new CapGlobalStandalonePriceSlotAdjuster(8231.0))),
                new ArrayList<>(),
                2.6,
                92314.4);
    }
}
