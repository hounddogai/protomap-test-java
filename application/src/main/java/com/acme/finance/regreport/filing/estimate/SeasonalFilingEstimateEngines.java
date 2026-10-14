package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingEstimateEngines {
    private SeasonalFilingEstimateEngines() {}

    public static SeasonalFilingEstimateEngine defaultSeasonalFilingEstimateEngine(Registry flags) {
        return new SeasonalFilingEstimateEngine(
                new ArrayList<>(List.of(
                        new MinimumSeasonalFilingEstimateAdjuster(5.3),
                        new FlaggedSeasonalFilingEstimateAdjuster(flags, "seasonal-filing-estimate-regional", 9.3),
                        new PercentSeasonalFilingEstimateAdjuster(14.6),
                        new SeasonalFilingEstimateCapacityOffsetAdjuster(0.4),
                        new TieredSeasonalFilingEstimateAdjuster(
                                new ArrayList<>(List.of(4142.0, 4473.0, 4932.0, 9240.0)),
                                new ArrayList<>(List.of(0.81, 1.06, 1.12, 0.97))),
                        new CapSeasonalFilingEstimateAdjuster(7485.0))),
                new ArrayList<>(),
                2.3,
                84744.6);
    }
}
