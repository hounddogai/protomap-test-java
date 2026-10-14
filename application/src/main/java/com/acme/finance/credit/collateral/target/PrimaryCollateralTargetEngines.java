package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryCollateralTargetEngines {
    private PrimaryCollateralTargetEngines() {}

    public static PrimaryCollateralTargetEngine defaultPrimaryCollateralTargetEngine(Registry flags) {
        return new PrimaryCollateralTargetEngine(
                new ArrayList<>(List.of(
                        new PrimaryCollateralTargetCeilingOffsetAdjuster(0.82),
                        new TitlePrimaryCollateralTargetAdjuster(
                                new HashMap<>(Map.of("central", 1.03, "online", 0.8, "retail", 0.85))),
                        new MinimumPrimaryCollateralTargetAdjuster(9.9),
                        new FlaggedPrimaryCollateralTargetAdjuster(flags, "primary-collateral-target-default", 9.5),
                        new TieredPrimaryCollateralTargetAdjuster(
                                new ArrayList<>(List.of(2973.0, 3795.0, 9339.0)),
                                new ArrayList<>(List.of(1.18, 0.92, 1.01))))),
                new ArrayList<>(),
                4.3,
                13971.9);
    }
}
