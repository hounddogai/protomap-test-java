package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CollateralMappingEngines {
    private CollateralMappingEngines() {}

    public static CollateralMappingEngine defaultCollateralMappingEngine(Registry flags) {
        return new CollateralMappingEngine(
                new ArrayList<>(List.of(
                        new FlaggedCollateralMappingAdjuster(flags, "collateral-mapping-rolling", -5.4),
                        new CapCollateralMappingAdjuster(3371.0),
                        new TieredCollateralMappingAdjuster(
                                new ArrayList<>(List.of(70.0, 2136.0, 4610.0, 7902.0)),
                                new ArrayList<>(List.of(1.04, 0.99, 1.1, 0.97))),
                        new RoundingCollateralMappingAdjuster(0.25))),
                new ArrayList<>(),
                1.8,
                54941.1);
    }
}
