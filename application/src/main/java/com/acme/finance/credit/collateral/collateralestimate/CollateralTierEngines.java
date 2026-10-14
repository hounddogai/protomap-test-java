package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralTierEngines {
    private CollateralTierEngines() {}

    public static CollateralTierEngine defaultCollateralTierEngine(Registry flags) {
        return new CollateralTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedCollateralTierAdjuster(flags, "collateral-tier-adaptive", -2.9),
                        new TieredCollateralTierAdjuster(
                                new ArrayList<>(List.of(915.0, 993.0, 9372.0)),
                                new ArrayList<>(List.of(1.19, 1.02, 0.92))),
                        new PercentCollateralTierAdjuster(-3.4),
                        new RegionCollateralTierAdjuster(new HashMap<>(Map.of("central", 1.29, "retail", 1.39, "west", 1.16))))),
                new ArrayList<>(),
                0.2,
                86750.9);
    }
}
