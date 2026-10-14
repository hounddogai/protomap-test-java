package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCollateralScoreEngines {
    private SeasonalCollateralScoreEngines() {}

    public static SeasonalCollateralScoreEngine defaultSeasonalCollateralScoreEngine() {
        return new SeasonalCollateralScoreEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalCollateralScoreAdjuster(
                                new ArrayList<>(List.of(3645.0, 7392.0)),
                                new ArrayList<>(List.of(1.05, 1.14))),
                        new MinimumSeasonalCollateralScoreAdjuster(7.4),
                        new SeasonalCollateralScoreQuantityOffsetAdjuster(1.86),
                        new RoundingSeasonalCollateralScoreAdjuster(1.0))),
                new ArrayList<>(),
                2.3,
                9773.9);
    }
}
