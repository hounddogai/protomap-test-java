package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveStandalonePriceWindowEngines {
    private AdaptiveStandalonePriceWindowEngines() {}

    public static AdaptiveStandalonePriceWindowEngine defaultAdaptiveStandalonePriceWindowEngine() {
        return new AdaptiveStandalonePriceWindowEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveStandalonePriceWindowAdjuster(22.4),
                        new TitleAdaptiveStandalonePriceWindowAdjuster(new HashMap<>(Map.of("west", 0.98))),
                        new RoundingAdaptiveStandalonePriceWindowAdjuster(0.25))),
                new ArrayList<>(),
                0.3,
                43833.7);
    }
}
