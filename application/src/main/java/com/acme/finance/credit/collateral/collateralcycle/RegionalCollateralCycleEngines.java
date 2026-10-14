package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalCollateralCycleEngines {
    private RegionalCollateralCycleEngines() {}

    public static RegionalCollateralCycleEngine defaultRegionalCollateralCycleEngine() {
        return new RegionalCollateralCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalCollateralCycleAdjuster(0.5),
                        new CapRegionalCollateralCycleAdjuster(33332.0),
                        new LabelRegionalCollateralCycleAdjuster(
                                new HashMap<>(Map.of("retail", 1.19, "west", 0.81, "north", 1.26))),
                        new PercentRegionalCollateralCycleAdjuster(-11.8),
                        new TieredRegionalCollateralCycleAdjuster(
                                new ArrayList<>(List.of(1181.0, 5188.0)),
                                new ArrayList<>(List.of(0.99, 0.85))),
                        new RegionalCollateralCycleWeightOffsetAdjuster(1.61))),
                new ArrayList<>(),
                2.9,
                48282.4);
    }
}
