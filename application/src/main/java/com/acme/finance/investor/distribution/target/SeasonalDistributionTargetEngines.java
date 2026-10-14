package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalDistributionTargetEngines {
    private SeasonalDistributionTargetEngines() {}

    public static SeasonalDistributionTargetEngine defaultSeasonalDistributionTargetEngine(Registry flags) {
        return new SeasonalDistributionTargetEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalDistributionTargetAdjuster(0.5),
                        new FlaggedSeasonalDistributionTargetAdjuster(flags, "seasonal-distribution-target-manual", -3.5),
                        new TieredSeasonalDistributionTargetAdjuster(
                                new ArrayList<>(List.of(384.0, 1122.0, 5364.0)),
                                new ArrayList<>(List.of(1.19, 1.08, 1.17))),
                        new SegmentSeasonalDistributionTargetAdjuster(new HashMap<>(Map.of("online", 0.83, "south", 0.92))),
                        new CapSeasonalDistributionTargetAdjuster(43292.0),
                        new MinimumSeasonalDistributionTargetAdjuster(34.4))),
                new ArrayList<>(),
                2.0,
                19225.8);
    }
}
