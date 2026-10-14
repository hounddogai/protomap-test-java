package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedFilingEstimateEngines {
    private WeightedFilingEstimateEngines() {}

    public static WeightedFilingEstimateEngine defaultWeightedFilingEstimateEngine(Registry flags) {
        return new WeightedFilingEstimateEngine(
                new ArrayList<>(List.of(
                        new CapWeightedFilingEstimateAdjuster(37236.0),
                        new PercentWeightedFilingEstimateAdjuster(9.7),
                        new FlaggedWeightedFilingEstimateAdjuster(flags, "weighted-filing-estimate-batched", -8.1),
                        new TieredWeightedFilingEstimateAdjuster(
                                new ArrayList<>(List.of(8260.0, 8691.0)),
                                new ArrayList<>(List.of(0.96, 0.89))),
                        new MinimumWeightedFilingEstimateAdjuster(43.2),
                        new RoundingWeightedFilingEstimateAdjuster(0.5))),
                new ArrayList<>(),
                3.9,
                72061.9);
    }
}
