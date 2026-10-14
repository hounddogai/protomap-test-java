package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalStandalonePriceWindowEngines {
    private SeasonalStandalonePriceWindowEngines() {}

    public static SeasonalStandalonePriceWindowEngine defaultSeasonalStandalonePriceWindowEngine() {
        return new SeasonalStandalonePriceWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalStandalonePriceWindowAdjuster(0.5),
                        new TitleSeasonalStandalonePriceWindowAdjuster(new HashMap<>(Map.of("west", 0.94, "north", 0.96))),
                        new CapSeasonalStandalonePriceWindowAdjuster(12894.0))),
                new ArrayList<>(),
                2.7,
                42767.0);
    }
}
