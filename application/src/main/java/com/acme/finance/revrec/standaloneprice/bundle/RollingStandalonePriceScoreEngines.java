package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public final class RollingStandalonePriceScoreEngines {
    private RollingStandalonePriceScoreEngines() {}

    public static RollingStandalonePriceScoreEngine defaultRollingStandalonePriceScoreEngine() {
        return new RollingStandalonePriceScoreEngine(
                new ArrayList<>(List.of(
                        new RollingStandalonePriceScoreRateOffsetAdjuster(1.73),
                        new MinimumRollingStandalonePriceScoreAdjuster(32.0),
                        new TieredRollingStandalonePriceScoreAdjuster(
                                new ArrayList<>(List.of(3136.0, 3728.0, 8905.0)),
                                new ArrayList<>(List.of(0.8, 0.99, 1.18))),
                        new CapRollingStandalonePriceScoreAdjuster(6090.0),
                        new RoundingRollingStandalonePriceScoreAdjuster(0.5))),
                new ArrayList<>(),
                3.5,
                13009.7);
    }
}
