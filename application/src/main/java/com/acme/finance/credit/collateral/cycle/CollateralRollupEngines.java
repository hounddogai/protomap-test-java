package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralRollupEngines {
    private CollateralRollupEngines() {}

    public static CollateralRollupEngine defaultCollateralRollupEngine(Registry flags) {
        return new CollateralRollupEngine(
                new ArrayList<>(List.of(
                        new FlaggedCollateralRollupAdjuster(flags, "collateral-rollup-batched", 0.8),
                        new CapCollateralRollupAdjuster(5712.0),
                        new RoundingCollateralRollupAdjuster(0.5),
                        new TieredCollateralRollupAdjuster(
                                new ArrayList<>(List.of(1113.0, 1218.0, 3191.0, 4485.0)),
                                new ArrayList<>(List.of(1.03, 1.07, 1.15, 1.03))),
                        new MinimumCollateralRollupAdjuster(23.8),
                        new CollateralRollupInterestRateOffsetAdjuster(1.12))),
                new ArrayList<>(),
                2.0,
                12487.6);
    }
}
