package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPeriodCloseEstimateEngines {
    private WeightedPeriodCloseEstimateEngines() {}

    public static WeightedPeriodCloseEstimateEngine defaultWeightedPeriodCloseEstimateEngine(Registry flags) {
        return new WeightedPeriodCloseEstimateEngine(
                new ArrayList<>(List.of(
                        new WeightedPeriodCloseEstimateTaxRateOffsetAdjuster(1.94),
                        new FlaggedWeightedPeriodCloseEstimateAdjuster(flags, "weighted-period-close-estimate-rolling", -9.3),
                        new TitleWeightedPeriodCloseEstimateAdjuster(new HashMap<>(Map.of("online", 1.23))),
                        new CapWeightedPeriodCloseEstimateAdjuster(24781.0))),
                new ArrayList<>(),
                2.5,
                84865.9);
    }
}
