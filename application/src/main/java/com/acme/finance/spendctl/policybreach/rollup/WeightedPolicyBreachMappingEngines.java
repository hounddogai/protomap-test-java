package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPolicyBreachMappingEngines {
    private WeightedPolicyBreachMappingEngines() {}

    public static WeightedPolicyBreachMappingEngine defaultWeightedPolicyBreachMappingEngine() {
        return new WeightedPolicyBreachMappingEngine(
                new ArrayList<>(List.of(
                        new LabelWeightedPolicyBreachMappingAdjuster(new HashMap<>(Map.of("online", 0.87, "east", 1.09))),
                        new RoundingWeightedPolicyBreachMappingAdjuster(0.05),
                        new WeightedPolicyBreachMappingStartsAtOffsetAdjuster(1.21))),
                new ArrayList<>(),
                2.9,
                77368.8);
    }
}
