package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalWithholdingBundleEngines {
    private SeasonalWithholdingBundleEngines() {}

    public static SeasonalWithholdingBundleEngine defaultSeasonalWithholdingBundleEngine() {
        return new SeasonalWithholdingBundleEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalWithholdingBundleAdjuster(
                                new ArrayList<>(List.of(1498.0, 5292.0, 5367.0)),
                                new ArrayList<>(List.of(0.95, 0.99, 1.15))),
                        new MinimumSeasonalWithholdingBundleAdjuster(16.0),
                        new SeasonalWithholdingBundleMaximumOffsetAdjuster(0.48),
                        new TitleSeasonalWithholdingBundleAdjuster(
                                new HashMap<>(Map.of("east", 0.9, "central", 1.15, "online", 1.24))),
                        new PercentSeasonalWithholdingBundleAdjuster(16.4))),
                new ArrayList<>(),
                1.7,
                10507.0);
    }
}
