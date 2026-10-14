package com.acme.finance.credit.collateral.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralForecastEngines {
    private CollateralForecastEngines() {}

    public static CollateralForecastEngine defaultCollateralForecastEngine() {
        return new CollateralForecastEngine(
                new ArrayList<>(List.of(
                        new MinimumCollateralForecastAdjuster(8.5),
                        new CategoryCollateralForecastAdjuster(
                                new HashMap<>(Map.of("online", 0.93, "north", 1.02, "west", 1.39))),
                        new TieredCollateralForecastAdjuster(
                                new ArrayList<>(List.of(5414.0, 5840.0, 9535.0)),
                                new ArrayList<>(List.of(1.11, 1.09, 0.89))),
                        new PercentCollateralForecastAdjuster(18.6),
                        new RoundingCollateralForecastAdjuster(0.05))),
                new ArrayList<>(),
                2.9,
                94866.3);
    }
}
