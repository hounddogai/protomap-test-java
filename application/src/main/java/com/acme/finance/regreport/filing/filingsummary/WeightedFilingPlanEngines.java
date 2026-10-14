package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedFilingPlanEngines {
    private WeightedFilingPlanEngines() {}

    public static WeightedFilingPlanEngine defaultWeightedFilingPlanEngine(Registry flags) {
        return new WeightedFilingPlanEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedFilingPlanAdjuster(flags, "weighted-filing-plan-seasonal", 5.7),
                        new TieredWeightedFilingPlanAdjuster(
                                new ArrayList<>(List.of(4278.0, 6612.0)),
                                new ArrayList<>(List.of(1.13, 0.94))),
                        new MinimumWeightedFilingPlanAdjuster(47.0),
                        new RoundingWeightedFilingPlanAdjuster(0.25),
                        new WeightedFilingPlanAttemptsOffsetAdjuster(1.23))),
                new ArrayList<>(),
                2.5,
                43668.7);
    }
}
