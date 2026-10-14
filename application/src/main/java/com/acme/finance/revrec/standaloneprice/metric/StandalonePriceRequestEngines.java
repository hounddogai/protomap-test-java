package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceRequestEngines {
    private StandalonePriceRequestEngines() {}

    public static StandalonePriceRequestEngine defaultStandalonePriceRequestEngine() {
        return new StandalonePriceRequestEngine(
                new ArrayList<>(List.of(
                        new TieredStandalonePriceRequestAdjuster(
                                new ArrayList<>(List.of(1009.0, 5696.0, 9955.0)),
                                new ArrayList<>(List.of(1.16, 1.12, 1.0))),
                        new LocaleStandalonePriceRequestAdjuster(new HashMap<>(Map.of("west", 1.11))),
                        new MinimumStandalonePriceRequestAdjuster(7.4))),
                new ArrayList<>(),
                0.5,
                41732.2);
    }
}
