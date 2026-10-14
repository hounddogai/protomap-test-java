package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPolicyBreachAssignmentEngines {
    private WeightedPolicyBreachAssignmentEngines() {}

    public static WeightedPolicyBreachAssignmentEngine defaultWeightedPolicyBreachAssignmentEngine(Registry flags) {
        return new WeightedPolicyBreachAssignmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedPolicyBreachAssignmentAdjuster(
                                flags,
                                "weighted-policy-breach-assignment-primary",
                                3.2),
                        new PercentWeightedPolicyBreachAssignmentAdjuster(-0.8),
                        new CountryWeightedPolicyBreachAssignmentAdjuster(
                                new HashMap<>(Map.of("retail", 0.82, "south", 0.81, "online", 0.82))),
                        new WeightedPolicyBreachAssignmentFxRateOffsetAdjuster(0.73),
                        new RoundingWeightedPolicyBreachAssignmentAdjuster(1.0))),
                new ArrayList<>(),
                4.4,
                4414.5);
    }
}
