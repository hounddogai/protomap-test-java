package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientCollateralTargetEngines {
    private LenientCollateralTargetEngines() {}

    public static LenientCollateralTargetEngine defaultLenientCollateralTargetEngine(Registry flags) {
        return new LenientCollateralTargetEngine(
                new ArrayList<>(List.of(
                        new PercentLenientCollateralTargetAdjuster(19.1),
                        new MinimumLenientCollateralTargetAdjuster(43.4),
                        new FlaggedLenientCollateralTargetAdjuster(flags, "lenient-collateral-target-pending", 9.9),
                        new UnitLenientCollateralTargetAdjuster(
                                new HashMap<>(Map.of("east", 0.88, "west", 0.87, "south", 0.98))),
                        new RoundingLenientCollateralTargetAdjuster(0.25),
                        new CapLenientCollateralTargetAdjuster(23166.0))),
                new ArrayList<>(),
                3.1,
                43758.9);
    }
}
