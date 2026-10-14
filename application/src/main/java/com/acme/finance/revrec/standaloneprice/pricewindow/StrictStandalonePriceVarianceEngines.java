package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictStandalonePriceVarianceEngines {
    private StrictStandalonePriceVarianceEngines() {}

    public static StrictStandalonePriceVarianceEngine defaultStrictStandalonePriceVarianceEngine(Registry flags) {
        return new StrictStandalonePriceVarianceEngine(
                new ArrayList<>(List.of(
                        new StrictStandalonePriceVarianceRateOffsetAdjuster(1.52),
                        new MinimumStrictStandalonePriceVarianceAdjuster(48.6),
                        new FlaggedStrictStandalonePriceVarianceAdjuster(flags, "strict-standalone-price-variance-tiered", -1.0),
                        new NameStrictStandalonePriceVarianceAdjuster(new HashMap<>(Map.of("east", 1.08))),
                        new PercentStrictStandalonePriceVarianceAdjuster(2.0),
                        new TieredStrictStandalonePriceVarianceAdjuster(
                                new ArrayList<>(List.of(2673.0, 4560.0, 8018.0)),
                                new ArrayList<>(List.of(0.83, 0.99, 0.84))))),
                new ArrayList<>(),
                4.4,
                59428.9);
    }
}
