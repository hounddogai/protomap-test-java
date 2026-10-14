package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CollateralThresholdEngines {
    private CollateralThresholdEngines() {}

    public static CollateralThresholdEngine defaultCollateralThresholdEngine() {
        return new CollateralThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredCollateralThresholdAdjuster(
                                new ArrayList<>(List.of(798.0, 1600.0, 8468.0)),
                                new ArrayList<>(List.of(0.89, 0.91, 0.82))),
                        new RoundingCollateralThresholdAdjuster(0.1),
                        new PercentCollateralThresholdAdjuster(-23.6),
                        new MinimumCollateralThresholdAdjuster(29.4))),
                new ArrayList<>(),
                0.6,
                9770.3);
    }
}
