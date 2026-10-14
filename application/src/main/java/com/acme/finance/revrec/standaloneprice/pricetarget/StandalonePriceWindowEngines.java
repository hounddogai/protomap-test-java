package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceWindowEngines {
    private StandalonePriceWindowEngines() {}

    public static StandalonePriceWindowEngine defaultStandalonePriceWindowEngine() {
        return new StandalonePriceWindowEngine(
                new ArrayList<>(List.of(
                        new StandalonePriceWindowMarginOffsetAdjuster(0.95),
                        new RoundingStandalonePriceWindowAdjuster(0.25),
                        new CapStandalonePriceWindowAdjuster(13074.0),
                        new MinimumStandalonePriceWindowAdjuster(26.5),
                        new LabelStandalonePriceWindowAdjuster(
                                new HashMap<>(Map.of("west", 1.37, "retail", 1.12, "online", 0.84))))),
                new ArrayList<>(),
                2.3,
                56572.0);
    }
}
