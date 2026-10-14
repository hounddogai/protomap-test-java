package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCollateralMetricEngines {
    private PendingCollateralMetricEngines() {}

    public static PendingCollateralMetricEngine defaultPendingCollateralMetricEngine() {
        return new PendingCollateralMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingCollateralMetricAdjuster(0.05),
                        new PendingCollateralMetricMaximumOffsetAdjuster(0.03),
                        new TieredPendingCollateralMetricAdjuster(
                                new ArrayList<>(List.of(4899.0, 5530.0, 6758.0, 7756.0)),
                                new ArrayList<>(List.of(1.2, 0.96, 1.13, 0.85))),
                        new LocalePendingCollateralMetricAdjuster(new HashMap<>(Map.of("east", 1.15, "west", 0.94))))),
                new ArrayList<>(),
                2.7,
                32894.5);
    }
}
