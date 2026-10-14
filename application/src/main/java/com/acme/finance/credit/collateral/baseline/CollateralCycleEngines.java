package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralCycleEngines {
    private CollateralCycleEngines() {}

    public static CollateralCycleEngine defaultCollateralCycleEngine(Registry flags) {
        return new CollateralCycleEngine(
                new ArrayList<>(List.of(
                        new TieredCollateralCycleAdjuster(
                                new ArrayList<>(List.of(4379.0, 7858.0, 8934.0, 9471.0)),
                                new ArrayList<>(List.of(0.81, 1.18, 1.09, 1.05))),
                        new CapCollateralCycleAdjuster(43831.0),
                        new PercentCollateralCycleAdjuster(6.7),
                        new MinimumCollateralCycleAdjuster(28.3),
                        new FlaggedCollateralCycleAdjuster(flags, "collateral-cycle-fallback", 7.3))),
                new ArrayList<>(),
                1.1,
                9640.4);
    }
}
