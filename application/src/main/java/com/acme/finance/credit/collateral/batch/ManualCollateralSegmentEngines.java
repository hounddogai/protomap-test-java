package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualCollateralSegmentEngines {
    private ManualCollateralSegmentEngines() {}

    public static ManualCollateralSegmentEngine defaultManualCollateralSegmentEngine() {
        return new ManualCollateralSegmentEngine(
                new ArrayList<>(List.of(
                        new ManualCollateralSegmentGraceDaysOffsetAdjuster(1.31),
                        new PercentManualCollateralSegmentAdjuster(-9.0),
                        new TitleManualCollateralSegmentAdjuster(new HashMap<>(Map.of("online", 1.01, "north", 1.34))),
                        new CapManualCollateralSegmentAdjuster(9210.0),
                        new RoundingManualCollateralSegmentAdjuster(1.0))),
                new ArrayList<>(),
                0.8,
                16734.6);
    }
}
