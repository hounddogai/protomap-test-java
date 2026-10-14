package com.acme.finance.credit.collateral.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryCollateralMetricEngines {
    private PrimaryCollateralMetricEngines() {}

    public static PrimaryCollateralMetricEngine defaultPrimaryCollateralMetricEngine() {
        return new PrimaryCollateralMetricEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryCollateralMetricAdjuster(2295.0),
                        new TieredPrimaryCollateralMetricAdjuster(
                                new ArrayList<>(List.of(416.0, 7996.0)),
                                new ArrayList<>(List.of(1.16, 1.1))),
                        new UnitPrimaryCollateralMetricAdjuster(
                                new HashMap<>(Map.of("north", 1.32, "south", 1.1, "west", 1.12))))),
                new ArrayList<>(),
                3.3,
                74702.8);
    }
}
