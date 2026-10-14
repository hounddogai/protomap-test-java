package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalDriverVarianceEngines {
    private SeasonalDriverVarianceEngines() {}

    public static SeasonalDriverVarianceEngine defaultSeasonalDriverVarianceEngine(Registry flags) {
        return new SeasonalDriverVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalDriverVarianceAdjuster(flags, "seasonal-driver-variance-manual", 4.7),
                        new CapSeasonalDriverVarianceAdjuster(4059.0),
                        new PercentSeasonalDriverVarianceAdjuster(20.6),
                        new RegionSeasonalDriverVarianceAdjuster(new HashMap<>(Map.of("east", 1.19, "south", 0.93))),
                        new MinimumSeasonalDriverVarianceAdjuster(36.7),
                        new RoundingSeasonalDriverVarianceAdjuster(0.5))),
                new ArrayList<>(),
                2.7,
                86883.4);
    }
}
