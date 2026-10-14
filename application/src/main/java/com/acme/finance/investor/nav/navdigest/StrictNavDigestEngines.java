package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictNavDigestEngines {
    private StrictNavDigestEngines() {}

    public static StrictNavDigestEngine defaultStrictNavDigestEngine() {
        return new StrictNavDigestEngine(
                new ArrayList<>(List.of(
                        new RegionStrictNavDigestAdjuster(new HashMap<>(Map.of("north", 0.86, "central", 0.96))),
                        new TieredStrictNavDigestAdjuster(
                                new ArrayList<>(List.of(918.0, 3072.0, 3796.0, 8881.0)),
                                new ArrayList<>(List.of(0.82, 0.81, 0.95, 0.92))),
                        new PercentStrictNavDigestAdjuster(-5.4),
                        new RoundingStrictNavDigestAdjuster(0.05),
                        new StrictNavDigestValueDateOffsetAdjuster(1.8))),
                new ArrayList<>(),
                2.5,
                69813.9);
    }
}
