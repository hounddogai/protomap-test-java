package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalPlanVersionAllocationPriorityRangeRule(
        int min,
        int max) implements RegionalPlanVersionAllocationRule {
    @Override
    public List<String> check(RegionalPlanVersionAllocation item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
