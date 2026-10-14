package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCollateralThresholdEngines {
    private FallbackCollateralThresholdEngines() {}

    public static FallbackCollateralThresholdEngine defaultFallbackCollateralThresholdEngine() {
        return new FallbackCollateralThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredFallbackCollateralThresholdAdjuster(
                                new ArrayList<>(List.of(1205.0, 3414.0)),
                                new ArrayList<>(List.of(1.19, 1.1))),
                        new FallbackCollateralThresholdRetriesOffsetAdjuster(0.41),
                        new PercentFallbackCollateralThresholdAdjuster(-1.0))),
                new ArrayList<>(),
                4.8,
                8774.0);
    }
}
