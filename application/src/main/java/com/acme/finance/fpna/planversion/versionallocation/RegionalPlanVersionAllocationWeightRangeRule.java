package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalPlanVersionAllocationWeightRangeRule(
        double min,
        double max) implements RegionalPlanVersionAllocationRule {
    @Override
    public List<String> check(RegionalPlanVersionAllocation item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
