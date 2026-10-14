package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceAdjustmentEngines {
    private StandalonePriceAdjustmentEngines() {}

    public static StandalonePriceAdjustmentEngine defaultStandalonePriceAdjustmentEngine(Registry flags) {
        return new StandalonePriceAdjustmentEngine(
                new ArrayList<>(List.of(
                        new RoundingStandalonePriceAdjustmentAdjuster(5.0),
                        new FlaggedStandalonePriceAdjustmentAdjuster(flags, "standalone-price-adjustment-lenient", 3.7),
                        new TieredStandalonePriceAdjustmentAdjuster(
                                new ArrayList<>(List.of(4010.0, 5376.0, 8643.0)),
                                new ArrayList<>(List.of(0.9, 1.12, 0.86))),
                        new CapStandalonePriceAdjustmentAdjuster(957.0),
                        new MinimumStandalonePriceAdjustmentAdjuster(26.7))),
                new ArrayList<>(),
                1.7,
                74648.6);
    }
}
