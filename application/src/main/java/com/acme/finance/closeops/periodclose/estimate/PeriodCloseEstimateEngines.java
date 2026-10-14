package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseEstimateEngines {
    private PeriodCloseEstimateEngines() {}

    public static PeriodCloseEstimateEngine defaultPeriodCloseEstimateEngine(Registry flags) {
        return new PeriodCloseEstimateEngine(
                new ArrayList<>(List.of(
                        new MinimumPeriodCloseEstimateAdjuster(31.7),
                        new PeriodCloseEstimateDiscountOffsetAdjuster(0.63),
                        new FlaggedPeriodCloseEstimateAdjuster(flags, "period-close-estimate-adaptive", -1.1),
                        new RoundingPeriodCloseEstimateAdjuster(0.25),
                        new TitlePeriodCloseEstimateAdjuster(new HashMap<>(Map.of("retail", 1.36, "west", 0.75))),
                        new TieredPeriodCloseEstimateAdjuster(
                                new ArrayList<>(List.of(177.0, 1378.0, 7534.0)),
                                new ArrayList<>(List.of(0.86, 1.15, 0.81))))),
                new ArrayList<>(),
                4.8,
                30042.5);
    }
}
