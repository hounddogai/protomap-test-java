package com.acme.finance.credit.collateral.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictCollateralTargetEngines {
    private StrictCollateralTargetEngines() {}

    public static StrictCollateralTargetEngine defaultStrictCollateralTargetEngine(Registry flags) {
        return new StrictCollateralTargetEngine(
                new ArrayList<>(List.of(
                        new CapStrictCollateralTargetAdjuster(2249.0),
                        new TieredStrictCollateralTargetAdjuster(
                                new ArrayList<>(List.of(1738.0, 4496.0, 8194.0)),
                                new ArrayList<>(List.of(1.17, 1.16, 1.19))),
                        new CategoryStrictCollateralTargetAdjuster(new HashMap<>(Map.of("north", 1.16, "west", 1.07))),
                        new FlaggedStrictCollateralTargetAdjuster(flags, "strict-collateral-target-regional", 4.1),
                        new StrictCollateralTargetSequenceOffsetAdjuster(1.65))),
                new ArrayList<>(),
                3.8,
                26423.5);
    }
}
