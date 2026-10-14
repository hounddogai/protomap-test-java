package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCollateralTargetEngines {
    private TieredCollateralTargetEngines() {}

    public static TieredCollateralTargetEngine defaultTieredCollateralTargetEngine() {
        return new TieredCollateralTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumTieredCollateralTargetAdjuster(36.6),
                        new CapTieredCollateralTargetAdjuster(30732.0),
                        new PercentTieredCollateralTargetAdjuster(-9.6),
                        new LabelTieredCollateralTargetAdjuster(new HashMap<>(Map.of("retail", 1.26))))),
                new ArrayList<>(),
                4.4,
                64366.2);
    }
}
