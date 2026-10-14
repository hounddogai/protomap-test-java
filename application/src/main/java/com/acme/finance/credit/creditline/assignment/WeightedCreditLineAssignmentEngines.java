package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCreditLineAssignmentEngines {
    private WeightedCreditLineAssignmentEngines() {}

    public static WeightedCreditLineAssignmentEngine defaultWeightedCreditLineAssignmentEngine(Registry flags) {
        return new WeightedCreditLineAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentWeightedCreditLineAssignmentAdjuster(-13.7),
                        new MinimumWeightedCreditLineAssignmentAdjuster(40.2),
                        new FlaggedWeightedCreditLineAssignmentAdjuster(flags, "weighted-credit-line-assignment-primary", 1.0),
                        new WeightedCreditLineAssignmentRateOffsetAdjuster(1.36),
                        new RegionWeightedCreditLineAssignmentAdjuster(
                                new HashMap<>(Map.of("south", 0.98, "north", 1.34, "east", 1.1))))),
                new ArrayList<>(),
                3.3,
                34952.1);
    }
}
