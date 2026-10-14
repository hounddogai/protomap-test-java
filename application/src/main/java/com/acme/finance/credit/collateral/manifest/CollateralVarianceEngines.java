package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralVarianceEngines {
    private CollateralVarianceEngines() {}

    public static CollateralVarianceEngine defaultCollateralVarianceEngine(Registry flags) {
        return new CollateralVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentCollateralVarianceAdjuster(16.7),
                        new CapCollateralVarianceAdjuster(3831.0),
                        new LabelCollateralVarianceAdjuster(new HashMap<>(Map.of("west", 0.96, "east", 0.86))),
                        new FlaggedCollateralVarianceAdjuster(flags, "collateral-variance-adaptive", 4.7),
                        new MinimumCollateralVarianceAdjuster(49.2))),
                new ArrayList<>(),
                1.2,
                39210.3);
    }
}
