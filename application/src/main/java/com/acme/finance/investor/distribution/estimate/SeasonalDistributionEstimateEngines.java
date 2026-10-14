package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalDistributionEstimateEngines {
    private SeasonalDistributionEstimateEngines() {}

    public static SeasonalDistributionEstimateEngine defaultSeasonalDistributionEstimateEngine(Registry flags) {
        return new SeasonalDistributionEstimateEngine(
                new ArrayList<>(List.of(
                        new SegmentSeasonalDistributionEstimateAdjuster(
                                new HashMap<>(Map.of("retail", 0.8, "west", 1.02, "north", 1.32))),
                        new TieredSeasonalDistributionEstimateAdjuster(
                                new ArrayList<>(List.of(684.0, 2774.0, 9353.0)),
                                new ArrayList<>(List.of(0.9, 0.82, 1.16))),
                        new FlaggedSeasonalDistributionEstimateAdjuster(flags, "seasonal-distribution-estimate-primary", -7.2),
                        new RoundingSeasonalDistributionEstimateAdjuster(0.5),
                        new PercentSeasonalDistributionEstimateAdjuster(20.0))),
                new ArrayList<>(),
                4.2,
                6350.5);
    }
}
