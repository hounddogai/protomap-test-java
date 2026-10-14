package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PendingCollateralThresholdEngines {
    private PendingCollateralThresholdEngines() {}

    public static PendingCollateralThresholdEngine defaultPendingCollateralThresholdEngine() {
        return new PendingCollateralThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredPendingCollateralThresholdAdjuster(
                                new ArrayList<>(List.of(1255.0, 6592.0, 6881.0)),
                                new ArrayList<>(List.of(1.07, 1.19, 1.16))),
                        new PercentPendingCollateralThresholdAdjuster(-3.1),
                        new RoundingPendingCollateralThresholdAdjuster(5.0))),
                new ArrayList<>(),
                4.9,
                32564.8);
    }
}
