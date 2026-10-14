package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalStandalonePriceVarianceEngines {
    private GlobalStandalonePriceVarianceEngines() {}

    public static GlobalStandalonePriceVarianceEngine defaultGlobalStandalonePriceVarianceEngine(Registry flags) {
        return new GlobalStandalonePriceVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalStandalonePriceVarianceAdjuster(-5.5),
                        new CapGlobalStandalonePriceVarianceAdjuster(16569.0),
                        new GlobalStandalonePriceVarianceRetriesOffsetAdjuster(0.3),
                        new SegmentGlobalStandalonePriceVarianceAdjuster(new HashMap<>(Map.of("east", 1.24, "west", 1.32))),
                        new RoundingGlobalStandalonePriceVarianceAdjuster(0.1),
                        new FlaggedGlobalStandalonePriceVarianceAdjuster(
                                flags,
                                "global-standalone-price-variance-primary",
                                -5.5))),
                new ArrayList<>(),
                0.7,
                29179.2);
    }
}
