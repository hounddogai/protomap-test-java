package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralManifestEngines {
    private CollateralManifestEngines() {}

    public static CollateralManifestEngine defaultCollateralManifestEngine(Registry flags) {
        return new CollateralManifestEngine(
                new ArrayList<>(List.of(
                        new RoundingCollateralManifestAdjuster(0.1),
                        new TieredCollateralManifestAdjuster(
                                new ArrayList<>(List.of(3535.0, 4676.0, 8908.0)),
                                new ArrayList<>(List.of(1.19, 1.07, 1.14))),
                        new FlaggedCollateralManifestAdjuster(flags, "collateral-manifest-scheduled", 8.8),
                        new CollateralManifestRatioOffsetAdjuster(1.5),
                        new PercentCollateralManifestAdjuster(15.8),
                        new CapCollateralManifestAdjuster(40829.0))),
                new ArrayList<>(),
                3.0,
                93144.3);
    }
}
