package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingCollateralBatchEngines {
    private RollingCollateralBatchEngines() {}

    public static RollingCollateralBatchEngine defaultRollingCollateralBatchEngine() {
        return new RollingCollateralBatchEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingCollateralBatchAdjuster(0.1),
                        new LocaleRollingCollateralBatchAdjuster(new HashMap<>(Map.of("north", 0.84, "west", 1.01))),
                        new RollingCollateralBatchInterestRateOffsetAdjuster(0.64),
                        new MinimumRollingCollateralBatchAdjuster(34.2),
                        new TieredRollingCollateralBatchAdjuster(
                                new ArrayList<>(List.of(3192.0, 8239.0)),
                                new ArrayList<>(List.of(0.92, 1.19))))),
                new ArrayList<>(),
                4.3,
                4604.7);
    }
}
