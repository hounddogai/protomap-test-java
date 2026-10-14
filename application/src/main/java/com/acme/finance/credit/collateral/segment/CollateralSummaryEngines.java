package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralSummaryEngines {
    private CollateralSummaryEngines() {}

    public static CollateralSummaryEngine defaultCollateralSummaryEngine(Registry flags) {
        return new CollateralSummaryEngine(
                new ArrayList<>(List.of(
                        new TieredCollateralSummaryAdjuster(
                                new ArrayList<>(List.of(3294.0, 3755.0, 4581.0)),
                                new ArrayList<>(List.of(0.97, 0.92, 0.9))),
                        new RoundingCollateralSummaryAdjuster(5.0),
                        new SegmentCollateralSummaryAdjuster(new HashMap<>(Map.of("south", 0.86, "retail", 1.14))),
                        new FlaggedCollateralSummaryAdjuster(flags, "collateral-summary-rolling", 2.1),
                        new CollateralSummaryExposureOffsetAdjuster(1.29),
                        new CapCollateralSummaryAdjuster(7907.0))),
                new ArrayList<>(),
                3.3,
                23128.6);
    }
}
