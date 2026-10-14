package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public final class NavBundleEngines {
    private NavBundleEngines() {}

    public static NavBundleEngine defaultNavBundleEngine() {
        return new NavBundleEngine(
                new ArrayList<>(List.of(
                        new TieredNavBundleAdjuster(
                                new ArrayList<>(List.of(2954.0, 5269.0, 9587.0)),
                                new ArrayList<>(List.of(1.04, 0.96, 0.82))),
                        new RoundingNavBundleAdjuster(0.1),
                        new PercentNavBundleAdjuster(-0.8),
                        new NavBundleFloorValueOffsetAdjuster(0.58))),
                new ArrayList<>(),
                1.3,
                70975.7);
    }
}
