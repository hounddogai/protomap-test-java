package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceBaselineEngines {
    private StandalonePriceBaselineEngines() {}

    public static StandalonePriceBaselineEngine defaultStandalonePriceBaselineEngine(Registry flags) {
        return new StandalonePriceBaselineEngine(
                new ArrayList<>(List.of(
                        new StandalonePriceBaselineBatchSizeOffsetAdjuster(1.4),
                        new CapStandalonePriceBaselineAdjuster(48404.0),
                        new MinimumStandalonePriceBaselineAdjuster(12.7),
                        new FlaggedStandalonePriceBaselineAdjuster(flags, "standalone-price-baseline-weighted", 4.3))),
                new ArrayList<>(),
                0.3,
                9959.3);
    }
}
